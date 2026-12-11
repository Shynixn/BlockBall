# Changelog

## Release 7.48.0

### Changes

* #777 Added support for Minecraft 26.4.x

---

## Release 7.47.0

### Changes

* #742 Added a way to spawn balls outside of games. Check out the [new wiki page](https://shynixn.github.io/BlockBall/wiki/site/spawns/) to find out how the spawns feature works.

### Bugs/Issues

* #773 Fixed gamemode spectator players could interact with the ball.

---

## Release 7.46.0

### Changes

* #739 Added a new /blockball rejoin command to rejoin the last game you played if it is still running. This command will also restore you to the same team you played on. This is not enabled per default and you need to give players the new permission blockball.rejoin.<arena_name> to allow them to use it. You can also give the permission blockball.rejoin.* to allow players to rejoin any arena they played in.

---

## Release 7.45.0

### Changes

* #768 Added support for Minecraft 26.3.x

---

## Release 7.44.3

### Changes

* #763 Updated the GeyserMC zip file to support the latest GeyserMC by switching to mapping files for the ball texture.
* #722 Changed `/blockball club join <arena> <club>` to support referee now. Club VS club games can now also be played with a referee. The referee does not need to be a member of any club and just uses "referee" as the club name.

### Bugs/Issues

* #765 Fixed ball is not correctly dereferenced when a player leaves the game while grabbing it.

---

## Release 7.44.1

### Bugs/Issues

* #760 Fixed ball glitches in Minecraft version 1.8.8 - 1.13.0

---

## Release 7.44.0

### Changes

* #757 Added a new property to the ball file called `dribblingWhileGrabbedEnabled`, which plays a dribble animation while a player is moving while grabbing a ball if enabled. This allows to setup games similar to BasketBall. 
* #757 Improved display of the ball in inventory while grabbing a ball.
* #757 This is a preparation update to eventually release the plugin MCBasketBall.

---

## Release 7.43.0

### Changes

* #755 Readded camera-based steering to the ball. You can now configure per interaction type if the player can control the pitch and spin of the ball by moving their camera after shooting it.
* #755 The default soccer_ball settings have been changed to be similar to the old ball. This includes camera-based steering and less bounciness. You may delete the plugins/BlockBall/ball folder to access the new balls.
* #755 Changed the [ball wiki page](https://shynixn.github.io/BlockBall/wiki/site/ball/) to reflect the new changes.

---

## Release 7.42.0

### Changes

* #753 Added new logging settings to the config.yml. It is highly recommended to delete the config.yml to let it be recreated.
* #753 You can now configure the log level of BlockBall for the main server console and BlockBall-only log file found in the /plugins/BlockBall/logs folder.
* #753 Log levels can be switched without server shutdown and applied via the /blockball reload command. This is useful for cases where you want to actively investigate something using DEBUG mode.

### Bugs/Issues

* #752 Fixed html color codes did not work in standard chat messages.

---

## Release 7.41.2

### Bugs/Issues

* #749 Fixed throw-ins and corner kicks positions were not calculated correctly.

---

## Release 7.41.1

### Bugs/Issues

* #747 Fixed compatibility with Paper 26.2 builds.

---

## Release 7.41.0

### Changes

* #527 Replacing the entire ball physics engine with the new 2026 ball engine. 
* #527 All information can be found on this new [wiki page](https://shynixn.github.io/BlockBall/wiki/site/ball/)
* #527 The ball is no longer tied to the arena and can be configured in the new ``plugins/BlockBall/ball`` folder.
* #527 Added new ball properties and replaced existing ones to make it more realistic. 
* #527 The ball can now be configured to have a realistic bounce, spin, and friction.
* #527 The ball now bounces off walls and players in a more realistic way.
* #527 The ball can be configured to allow grabbing and throwing. A sample ball called hand_ball.yml is included in the ``plugins/BlockBall/ball`` folder.
* #527 Added configurable ball interactions. You can now configure to take sprinting, sneaking, selected hotbar slots, and more into account when interacting with the ball. e.g. the ball can be shot further while sprinting, the ball can do a left curve when the left slots are selected 
* #527 A sample ball called ``curve_ball.yml`` is available to see how to configure such interactions.
* #527 The [developer api](https://shynixn.github.io/BlockBall/wiki/site/api/) has changed. You can now spawn balls outside of games and use it for other minigames or purposes on your server.
* #744 Added support for Minecraft 26.2
* #743 Added a new flag to allow or deny block and items interactions during BlockBall in Minigame mode.

---

## Release 7.40.3

### Bugs/Issues

* #740 Fixed scoreboard race conditions which could cause players to see a wrong scoreboard.

---

## Release 7.40.2

### Changes

* #734 Fix club game reference property loading

---

## Release 7.40.1

### Bugs/Issues

* #732 Replace the goal kick and corner kick detection with dedicated out areas. Take a look at the updated  [wiki page](https://shynixn.github.io/BlockBall/wiki/site/game#advanced-features)  
