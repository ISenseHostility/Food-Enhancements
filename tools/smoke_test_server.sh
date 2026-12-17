#!/usr/bin/env bash
# Starts a loader's development server with a throwaway data pack that checks the mod in game, and
# fails if the server logs an error loading recipes, advancements, tags or loot tables, or a check
# fails. Run it after building the version, from anywhere:
#
#   tools/smoke_test_server.sh 26.4 neoforge
#
# The data pack checks that:
#   - illagers (pillager, illusioner) drop illager flesh and other mobs don't, and the other mob
#     drops the mod adds (loot rolled as if each mob had been killed);
#   - a composter takes the mod's food (a hopper feeds it toast);
#   - shears cut a pumpkin into slices and lose one point of durability, or break on their last
#     one, while a pumpkin on its own still crafts into vanilla's pumpkin seeds (1.21.1 and newer,
#     which have the crafter);
#   - the mod's items are in the tags other mods read (1.21.1 and newer, which have `execute if items`).
set -euo pipefail

if [ $# -ne 2 ]; then
  echo "usage: $0 <minecraft version folder> <fabric|forge|neoforge>" >&2
  exit 2
fi
version=$1 loader=$2
root=$(cd "$(dirname "$0")/.." && pwd)
project="$root/$version"
[ -d "$project/$loader" ] || { echo "no $loader project in $version" >&2; exit 2; }

run="$project/$loader/runs/server"
log="$project/$loader/build/smoke-test.log"
mkdir -p "$run" "$(dirname "$log")"
rm -rf "$run/world" "$run/logs" "$run/crash-reports"

echo "eula=true" > "$run/eula.txt"
cat > "$run/server.properties" <<'PROPS'
online-mode=false
level-type=minecraft\:flat
generator-settings={"layers":[{"block":"minecraft:bedrock","height":1},{"block":"minecraft:grass_block","height":1}],"biome":"minecraft:plains"}
generate-structures=false
spawn-protection=0
server-port=0
function-permission-level=4
PROPS

# The data pack: a load function that sets the checks up and a check function that runs once the
# crafters and the hopper have had time to work.
case "$version" in
  1.20.1)
    functions=functions
    mcmeta='{"pack":{"pack_format":15,"description":"Food Enhancements smoke test"}}'
    newer=false ;;
  1.21.1)
    functions=function
    mcmeta='{"pack":{"pack_format":48,"description":"Food Enhancements smoke test"}}'
    newer=true ;;
  *)
    functions=function
    mod_mcmeta="$project/common/src/main/resources/pack.mcmeta"
    min=$(grep -o '"min_format": *[0-9]*' "$mod_mcmeta" | grep -o '[0-9]*$')
    max=$(grep -o '"max_format": *[0-9]*' "$mod_mcmeta" | grep -o '[0-9]*$')
    mcmeta="{\"pack\":{\"min_format\":$min,\"max_format\":$max,\"description\":\"Food Enhancements smoke test\"}}"
    newer=true ;;
esac
case "$version" in
  26.*) egg=minecraft:blue_egg ;;
  *) egg=minecraft:egg ;;
esac

pack="$run/world/datapacks/fe_smoke"
mkdir -p "$pack/data/fe_smoke/$functions" "$pack/data/minecraft/tags/$functions"
echo "$mcmeta" > "$pack/pack.mcmeta"
echo '{"values":["fe_smoke:start"]}' > "$pack/data/minecraft/tags/$functions/load.json"
start="$pack/data/fe_smoke/$functions/start.mcfunction"
check="$pack/data/fe_smoke/$functions/check.mcfunction"

negate() { # turns "if ..." into "unless ..." and back
  case "$1" in if\ *) echo "unless ${1#if }" ;; unless\ *) echo "if ${1#unless }" ;; esac
}
check_line() { # <condition> <description>
  echo "execute $1 run say SMOKE OK: $2"
  echo "execute $(negate "$1") run say SMOKE FAIL: $2"
}

{
  echo "forceload add 0 0"
  # Drops, rolled 20 times each as if the mob had been killed
  x=0
  for test in pillager:illager_flesh:drops illusioner:illager_flesh:drops zombie:illager_flesh:never \
              spider:spider_leg:drops cave_spider:cave_spider_leg:drops squid:squid_tentacle:drops bat:bat_wing:drops; do
    IFS=: read -r mob item expect <<< "$test"
    echo "setblock $x -50 0 minecraft:chest"
    echo "summon minecraft:$mob $x -50 4 {NoAI:1b,Silent:1b,Invulnerable:1b,Tags:[\"fe_smoke\"]}"
    for _ in $(seq 1 20); do echo "loot insert $x -50 0 kill @e[type=minecraft:$mob,tag=fe_smoke,limit=1]"; done
    if [ "$expect" = drops ]; then
      check_line "if data block $x -50 0 Items[{id:\"food_enhancements:$item\"}]" "$mob drops $item"
    else
      check_line "unless data block $x -50 0 Items[{id:\"food_enhancements:$item\"}]" "$mob drops no $item"
    fi
    x=$((x + 2))
  done
  echo "tp @e[tag=fe_smoke] 0 -400 0"

  # A hopper feeds toast (composts 85% of the time) into a composter
  echo "setblock 0 -51 8 minecraft:composter"
  echo "setblock 0 -50 8 minecraft:hopper[facing=down]"
  echo "item replace block 0 -50 8 container.0 with food_enhancements:toast 64"

  if $newer; then
    # Crafters craft into the chest below them when powered
    for c in "4:minecraft:shears" "8:" "12:minecraft:shears[minecraft:damage=237]"; do
      cx=${c%%:*} tool=${c#*:}
      echo "setblock $cx -51 8 minecraft:chest"
      echo "setblock $cx -50 8 minecraft:crafter[orientation=down_north]"
      echo "item replace block $cx -50 8 container.0 with minecraft:pumpkin"
      [ -n "$tool" ] && echo "item replace block $cx -50 8 container.1 with $tool"
      echo "setblock $((cx + 1)) -50 8 minecraft:redstone_block"
    done

    # Tags other mods read
    echo "setblock 0 -50 12 minecraft:chest"
    slot=0
    for test in "food_enhancements:golden_berries #minecraft:piglin_loved" \
                "food_enhancements:illager_flesh #c:foods/raw_meat" \
                "food_enhancements:cooked_fish_fillet #c:foods/cooked_fish" \
                "food_enhancements:milk_bottle #c:drinks/milk" \
                "food_enhancements:pumpkin_soup #c:foods/soup" \
                "minecraft:shears #food_enhancements:shears" \
                "$egg #food_enhancements:eggs" \
                "food_enhancements:pumpkin_slice #food_enhancements:pumpkin_slices" \
                "minecraft:cod #food_enhancements:raw_fish" \
                "!minecraft:pufferfish #food_enhancements:raw_fish"; do
      item=${test%% *} tag=${test#* }
      if [ "${item:0:1}" = "!" ]; then
        item=${item:1}
        echo "item replace block 0 -50 12 container.$slot with $item"
        check_line "unless items block 0 -50 12 container.$slot $tag" "$item is not in $tag"
      else
        echo "item replace block 0 -50 12 container.$slot with $item"
        check_line "if items block 0 -50 12 container.$slot $tag" "$item is in $tag"
      fi
      slot=$((slot + 1))
    done
  fi

  echo "schedule function fe_smoke:check 60t"
} > "$start"

{
  check_line "unless block 0 -51 8 minecraft:composter[level=0]" "toast composts"
  if $newer; then
    check_line "if data block 4 -51 8 Items[{id:\"food_enhancements:pumpkin_slice\",count:9}]" "shears cut a pumpkin into 9 slices"
    check_line "if data block 4 -51 8 Items[{id:\"minecraft:shears\",components:{\"minecraft:damage\":1}}]" "shears lose one point of durability"
    check_line "if data block 8 -51 8 Items[{id:\"minecraft:pumpkin_seeds\",count:4}]" "a pumpkin still crafts into 4 pumpkin seeds"
    check_line "if data block 12 -51 8 Items[{id:\"food_enhancements:pumpkin_slice\",count:9}]" "worn-out shears still cut a pumpkin"
    check_line "unless data block 12 -51 8 Items[{id:\"minecraft:shears\"}]" "worn-out shears break"
  fi
  echo "say SMOKE DONE"
  echo "stop"
} > "$check"

echo "Starting the $loader server for Minecraft $version (log: $log)"
cd "$project"
status=0
timeout 1500 ./gradlew --console=plain ":$loader:runServer" > "$log" 2>&1 < /dev/null || status=$?
if [ "$status" -eq 124 ]; then
  echo "The server did not stop within 25 minutes."
fi

# Errors the game logs while loading data, and errors in general
data_errors='Failed to (validate|load|parse)|Couldn.t (parse|load)|Parsing error|validation problem|No key [a-z_]+ in|Unknown (item|recipe|registry|element)|Error loading|/(ERROR|FATAL)\]'
noise='kqueue|SystemInfoProvider|oshi'
errors=$(grep -E "$data_errors" "$log" | grep -v -E "$noise" | grep -v -E '^\s+at ' || true)
results=$(grep -o -E 'SMOKE (OK|FAIL): .*|SMOKE DONE' "$log" || true)

echo "$results" | grep -E 'SMOKE (OK|FAIL)' || true
failed=false
if [ -n "$errors" ]; then
  echo "The server logged errors:"
  echo "$errors" | cut -c1-400 | head -50
  failed=true
fi
if echo "$results" | grep -q 'SMOKE FAIL'; then
  failed=true
fi
if ! echo "$results" | grep -q 'SMOKE DONE'; then
  echo "The checks did not finish. The end of the log:"
  tail -40 "$log"
  failed=true
fi

if $failed; then
  echo "Smoke test FAILED for $loader on Minecraft $version"
  exit 1
fi
echo "Smoke test passed for $loader on Minecraft $version: $(echo "$results" | grep -c 'SMOKE OK') checks"
