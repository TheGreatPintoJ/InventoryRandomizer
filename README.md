This plugin is inspired by Baablu's video - [Can you beat Minecraft if your Inventory is Random](https://www.youtube.com/watch?v=p7zAn-SvjFw)

## Commands
- `randominventory`:
  - Usage: `/ri [start|stop|delay]`
  - Description: Manage random inventory challenge
  - Permission: `randomizer.command.randominventory`
  - Aliases: [`ri`]
- `randomdrops`:
  - Usage: `/rd [static|random]`
  - Description: Switch random drops type
  - Permission: `randomizer.command.randomdrops`
  - Aliases: [`rd`]

## How the randomizer works
The randomizer loops through every slot in a player's inventory, and checks it for a plugin-specific tag. If the slot's item --has-- the tag (or is an empty slot), the randomizer gives that slot a random type and amount, plus the plugin-specific tag. As a result of this, there is a chance the item will be air or have the amount zero, which will make it an empty slot.

## Roadmap (no promises)
- Add configurable warning

Feature ideas welcome (create an issue on the GitHub repository)
