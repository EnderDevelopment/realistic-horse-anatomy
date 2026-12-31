# HorseRealism - Minecraft Horse Genetics and Breeding Plugin

HorseRealism is a Minecraft server plugin that adds a realistic genetics and breeding system to horses and other tameable mounts. Every horse receives a hidden genetic profile with speed, jump and health traits, foals inherit blended traits from their parents with small mutations, and a pedigree command lets players track the bloodline of their mounts. The plugin makes horse breeding a meaningful long-term activity on survival and roleplay servers, because good bloodlines genuinely produce faster, stronger horses.

## Install

1. Build the plugin with Maven (`mvn package`) or download the prebuilt `plugin.jar`.
2. Copy the jar into your server's `plugins` folder.
3. Restart the server. The plugin requires Paper (or a compatible fork) for Minecraft 1.21 running Java 21.
4. Verify in the server log that you see `HorseRealism enabled: trait genetics and lineage are active.`

## Use

1. Ride any horse and run `/horsestats` to see its genetic traits (speed, jump, health as percentages with a star rating) and its recorded dam and sire. Wild-born horses without lineage are reported as such.
2. Breed two horses as usual in vanilla Minecraft. The foal automatically receives the average of both parents' traits plus a random mutation of -10 to +10 percent (clamped to 50-150), and the parents' names are stored in the foal's pedigree.
3. Name your horses with a name tag before breeding so their names appear in their foals' lineage. Unnamed parents fall back to their own recorded pedigree names.
4. Newly spawned wild horses get natural trait variation (70-130 percent per trait), so no two wild horses are identical and selective breeding is worthwhile.
5. Traits are applied as attribute modifiers and stored in the horse's persistent data, so they survive server restarts.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/e4b20d42-76ec-4c61-bb58-e227c6111e6b?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=e4b20d42-76ec-4c61-bb58-e227c6111e6b
