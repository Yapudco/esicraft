# 📝 Historique des changements

Les changements récents du plugin, du plus récent au plus ancien. Le guide du joueur est dans le [README](README.md).

## 29/11/2026 (cultures du Sylvain)

### Nouveautés
- **Sylvain** : les cultures à moins de 8 blocs de lui poussent 50 % plus vite (une chance sur deux de gagner un stade de plus à chaque poussée), pour tous ceux qui cultivent près de lui, et en plus de la saison naturelle. Réglages : `sylvan.growth.*`.

## 29/11/2026 (commande admin resetpeak)

### Nouveautés
- **`/esicraftadmin resetpeak <guilde>`** : remet à zéro le pic de membres d'une guilde. Les quotas d'Âge se calculent sur le plus grand effectif atteint pendant l'Âge (pour empêcher de faire sortir ses membres avant de donner) ; cette commande les ramène à l'effectif actuel quand des membres sont partis pour de bon.

## 28/11/2026 (quota de fer de l'Âge 1 divisé par deux)

### Changements
- **Âge 2** : le quota de **fer brut** à donner depuis l'Âge 1 passe de 750 à 375 (pour une guilde d'un joueur ; il grandit toujours avec le nombre de membres). Les serveurs déjà installés doivent modifier `ages.age-2.requirements.RAW_IRON` dans leur `config.yml`, puis taper `/esicraft reload`.

## 27/11/2026 (seau libre)

### Changements
- **Seau** : il n'est plus verrouillé avant l'Âge 2 et peut être fabriqué par tous les métiers dès l'Âge 1. Les cisailles et les outils en fer restent réservés comme avant.

## 23/11/2026 (aéroports, train non instantané, rails protégés, chevaux)

### Nouveautés
- **Aéroports** : l'élytre ne s'ouvre plus qu'au décollage depuis une piste (bande d'au moins 32 × 3 blocs de béton noir, reconnue automatiquement) et à partir de l'Âge 4. Se poser hors piste abîme l'élytre. Aucune restriction dans l'End ni dans le monde de ressources. Réglages : `airports.*`.
- **Train non instantané** : `/station` n'est plus une téléportation. Le voyageur et un wagonnet suivent le tracé des rails à grande vitesse, donc plus la ligne est longue, plus le trajet dure (30 blocs par seconde, de 5 secondes à 10 minutes). Le voyageur est invulnérable, ne peut pas frapper, et est déposé à l'arrivée même s'il se déconnecte. Réglages : `rail.ride.*`.
- **Rails protégés** : hors territoire (terrain neutre compris), les rails posés par une guilde ne se cassent pas à la main depuis une autre guilde ; il faut de la TNT. Alliés, vassaux et opérateurs peuvent les modifier. Les rails posés avant cette règle ou par un joueur sans guilde restent cassables. Réglage : `rail.protection.enabled`.
- **Chevaux plus rapides** : toute monture de selle (cheval, âne, mulet, lama, chameau) reçoit Vitesse I ; l'Écurie de guilde passe à Vitesse II. Réglages : `mounts.*`.

## 17/11/2026 (métiers et spécialisations alignés sur le guide)

### Corrections
- **Légion Guerrière** : le malus de -25 % ne touche plus que les minerais et les récoltes (plus le bois ni la pierre), partout, et aussi la récolte d'un clic droit du Sylvain. Le +30 % de dégâts contre les monstres vaut désormais aussi à l'arc, à l'arbalète et au trident.
- **Enclave Champêtre** : le butin de **tous** les animaux est doublé (sans jamais dupliquer selle, armure, contenu de coffre ni objet porté) ainsi que celui de **toutes** les pierres (pierre, cobblestone, deepslate, tuf, basalte, granite, diorite, andésite, calcite, blackstone, dripstone).
- **Industrie Souterraine** : le +20 % de dégâts magiques s'applique vraiment (potions, poison, wither, souffle du dragon, et monstres magiques même quand ils tirent).
- **Conclave Arcanique** : le -50 % de dégâts magiques couvre les mêmes dégâts, poison et wither compris.
- **Nain** : ne fabrique plus ni épées ni armures en métal, à aucun Âge (il peut toujours en porter et en utiliser). Sa lenteur ne joue plus que de jour, sous un ciel dégagé.
- **Arcaniste** : potions jetables et alambics deviennent accessibles à tous à l'Âge 4 (réservés à l'Arcaniste avant). La durée +25 % vaut aussi pour les potions jetées.
- **Forgeron** : le bonus de fonte ne concerne que les lingots, et le lingot gratuit tombe au sol si l'inventaire est plein au lieu d'être perdu.

### Documentation
- Les officiers peuvent choisir la spécialisation (et pas seulement le chef) ; le guide précise les conditions d'un changement (nouveau membre avec 2 h de jeu, ou allégeance après une conquête ; jamais pendant une attaque).

## 12/11/2026 (Greed plus lent)

### Changements
- **Greed** : le multiplicateur monte moins vite (×2 en ~7 s au lieu de ~4,5 s, ×20 en ~34 s au lieu de ~22 s). Réglage : `taverns.greed.step-ticks`. L'avantage de la maison ne change pas.

## 12/11/2026 (Greed à la taverne)

### Nouveautés
- **Greed** (taverne) : un multiplicateur part de ×1,00 et grimpe de plus en plus vite ; il faut cliquer sur « Encaisser » avant qu'il n'explose, sinon la mise est perdue. Point d'explosion aléatoire avec 4 % d'avantage pour la maison, plafond ×20 (abaissé si la banque de la taverne ne peut pas payer). Réglages : `taverns.greed.max-multiplier`, `taverns.greed.house-edge`.

## 12/11/2026 (bras de fer plus difficile)

### Changements
- **Bras de fer** : le champion pousse plus souvent (40 % avant chaque poing au départ, jusqu'à 75 %), le temps pour cliquer passe à 1,3 s au début et 0,6 s au plus court, et un poing sur quatre (dès le 2e tour) est une **feinte** à ne pas toucher (−2 crans si on clique dessus). Réglages : `taverns.arm-wrestling.champion-push`, `champion-push-max`, `feint-chance`.

## 12/11/2026 (tutoriel étoffé)

### Changements
- **Tutoriel** : 4 nouvelles quêtes (lire le livre des règles, déposer 100 pièces dans la banque de guilde, faire un don pour l'Âge, entrer dans une taverne), soit 9 en tout. Bonus final porté à 400 pièces. Les joueurs qui avaient déjà fini l'ancien tutoriel gardent leur progression et peuvent faire les nouvelles quêtes (récompense de chaque quête, sans second bonus final).

## 12/11/2026 (bras de fer plus lent)

### Changements
- **Bras de fer** : rythme nettement ralenti. On a 1,5 s pour cliquer sur le poing au début (0,7 s au plus court, contre 0,25 s avant), et 0,75 à 1,5 s de pause entre deux poings. Réglages : `taverns.arm-wrestling.start-window-ticks` et `min-window-ticks`.

## 12/11/2026 (tavernes ouvertes à la guilde)

### Changements
- **Tavernes** : les membres de la guilde propriétaire peuvent de nouveau jouer contre leur propre maison (pile ou face, roulette, machine à sous, dés, bras de fer, course de cochons).

## 12/11/2026 (messages privés et parrainage)

### Changements
- **Messages privés désactivés** : `/msg`, `/tell`, `/w`, `/r` et leurs équivalents (préfixes `minecraft:` et Essentials compris) sont refusés et retirés de l'auto-complétion. Liste réglable : `chat.blocked-commands`.
- **Parrainage** : il faut désormais **15 h de jeu** (au lieu de 5) pour devenir parrain (`mentoring.mentor-min-hours`).

## 12/11/2026 (banque de guilde)

### Nouveautés
- **Menu de la banque** (`/banque`) : offres reçues et envoyées, dettes, créances et coffres communs en un seul écran. On accepte, refuse, rembourse, efface ou retire une offre d'un clic.
- **Taux d'intérêt au choix** : le prêteur règle le montant et le taux (0 à 50 %, 10 % par défaut) dans le menu, qui affiche les intérêts et la somme à rendre. En commande : `/banque pret <guilde> <montant> [taux]`. Réglages : `loans.min-interest-percent`, `loans.max-interest-percent`.

## 12/11/2026 (de quoi tenir un an)

### Nouveautés
- **Monde de ressources** (`/ressources`) : un monde minier séparé, remis à neuf chaque semaine (lundi 5 h par défaut). Minerai frais, PvP libre, aucune revendication possible. Avertissements avant la remise à zéro, retour automatique à la surface, portails désactivés. Réglages : `resource-world.*`.
- **Marchand itinérant de guilde** (`/marchand`) : chaque jour, un marchand rare s'installe 6 heures près du Nexus d'une guilde tirée au sort. Tout le monde peut venir lui acheter (2 achats par jour) ; la guilde hôte touche 75 pièces par achat d'un visiteur étranger. Réglages : `guild-merchant.*`.
- **Bâtiments de guilde** (`/batiment`) : forge, bibliothèque et écurie, détectées comme la taverne (blocs requis dans un chunk du territoire). Forge : usure −20 %, enclumes à moitié prix. Bibliothèque : +15 % d'expérience, un niveau rendu à l'enchantement. Écurie : Vitesse et Régénération pour les montures.
- **Commandes d'achat à l'Hôtel des Ventes** (`/ah commande`, `/ah commandes`) : « j'achète 64 diamants à tel prix ». La somme est bloquée, chacun peut livrer et être payé aussitôt, l'acheteur retire ses objets quand il veut, l'annulation rembourse le reste.
- **Trois jeux de taverne** : dés (deux dés contre la maison), bras de fer (jeu d'adresse contre le champion, 6 parties par jour) et course de cochons (×3,6).
- **Tutoriel guidé en quêtes** (`/tutoriel`) : choisir un métier, rejoindre une guilde, premier contrat, monde de ressources, premier échange à l'HDV. Barre de progression, récompenses à chaque étape et bonus final.

### Correctifs
- Le **Marchand du Marché Noir** était bloqué par la règle « commerce réservé au Syndicat Marchand ou à l'Âge 4 » à l'ouverture de son inventaire : il est ouvert à tous, comme annoncé.

## 11/11/2026 (audit, quatrième passe)

### Sécurité : triche et boucles de jeu abusées
- **Immunité par Nexus mort** : un Nexus détruit sans annexion (par un joueur sans guilde, par exemple un second compte) restait mort pour toujours. La guilde ne pouvait plus être raidée ni assiégée, tout en gardant terres et banque. Le Nexus **renaît** maintenant avec un quart de ses PV à la fin des 30 minutes de vulnérabilité.
- **Vol du coup final** : la conquête revenait à l'auteur du dernier coup. Un complice sans guilde portait ce coup pour éviter l'annexion, ou une guilde complice raflait le butin. Le vainqueur est désormais la guilde qui a infligé **le plus de dégâts** dans les 10 dernières minutes.
- **Siège « bouclier »** : une guilde déjà engagée dans un siège ne pouvait pas en subir un autre. Deux guildes complices se déclaraient donc des sièges à tour de rôle pour devenir inattaquables. Une guilde ne mène qu'un siège à la fois, mais peut en subir jusqu'à 3 (`siege.max-incoming`).
- **Roulette russe** : changer de spécialisation remettait les PV max du Nexus à leur valeur de base et effaçait le malus d'une défaite. L'écart gagné ou perdu est conservé.
- **Spécialisation** : plus de changement pendant un raid, un siège ou dans les 10 minutes suivant une attaque du Nexus.
- **Hordes** : les monstres d'une horde achetée ne lâchent plus crânes de Wither squelette, totems, selles ni équipement, et ne comptent plus comme trophées de chasse pour l'arbre du Nexus.

### Correctifs
- **Nexus détruit plusieurs fois** : pendant une horde, chaque monstre arrivant sur un Nexus déjà détruit relançait la destruction (annonce, vulnérabilité remise à zéro, −35 % en bourse à chaque fois).
- **Paris sur les raids** : un raid terminé sans vainqueur (durée maximale atteinte, horde volatilisée) était réglé comme une victoire de l'attaquant. Les mises sont remboursées.
- **Pomme dorée lâchée sur le Nexus** : elle était consommée même quand le soin était refusé (juste après une attaque).
- **Sièges** : si la cible disparaît avant le siège, les frais de déclaration sont rendus (ils étaient perdus).

### Optimisations
- La vérification des enchantements à chaque clic d'inventaire ne copie plus les métadonnées des objets non enchantés.

## 09/11/2026 (audit, troisième passe)

### Sécurité : triche et boucles de jeu abusées
- **Faux raids et appels à l'aide** : une guilde faisait lancer par un complice une horde de quelques monstres contre elle-même, appelait ses alliés avec `/aide`, et chaque allié touchait 250 pièces prises dans sa banque. C'était un moyen de vider la banque (qu'on ne peut pas retirer) vers les poches de joueurs alliés. La prime de renfort n'est versée que pour une vraie horde (12 monstres au moins, deux victoires comptées par jour contre le même attaquant).
- **Paris truqués** : plus de paris sur une horde de moins de 12 monstres. Son issue se décidait entre complices et des amis extérieurs misaient à coup sûr. La quête « Lancer 3 hordes » ne compte plus ces fausses hordes non plus.
- **Coffres en combat** : le message de combat annonçait « coffres bloqués », mais rien ne le faisait. Un joueur sur le point de mourir rangeait son équipement dans un coffre de l'Ender ou une boîte de shulker, et son tueur ne récupérait rien. En combat, on ne peut plus ouvrir de coffre, tonneau, shulker, coffre de l'Ender, wagonnet ou âne à coffre (un coffre déjà ouvert se referme), ni donner d'objets à l'Âge de sa guilde ou en sacrifier au Nexus.
- **Arènes de duel** : rien ne les protégeait. Pendant un duel avec mise, on cassait le sol sous l'adversaire : il tombait de 280 blocs, sa « chute » donnait la victoire et la mise. Un joueur volant pouvait aussi démonter les plateformes. Les arènes sont indestructibles (hors créatif) et réparées avant chaque duel.
- **Territoires** : une flèche tirée de l'extérieur brisait les pots décorés d'une guilde, et leur contenu tombait. Les projectiles d'un étranger ne cassent plus aucun bloc d'un territoire. La **canne à pêche** ne tire plus hors d'un territoire ses animaux, villageois, supports d'armure, wagonnets ni les objets au sol.
- **Gares** : construire une gare (500 pièces de la banque) compte dans le plafond quotidien des officiers. Un officier pouvait vider la banque en construisant et démantelant des gares à la chaîne.

### Correctifs
- **Pluie de météorites** : le minerai ne tombe plus que sur du terrain naturel. Il remplaçait aussi les constructions hors territoire : un coffre écrasé perdait tout son contenu.

## 09/11/2026 (audit, suite)

### Sécurité : comptes multiples et boucles de jeu abusées
- **Carnet des connexions** : le plugin retient les adresses utilisées par chaque compte pendant 30 jours (empreintes salées, jamais l'adresse en clair). Deux comptes qui ont joué depuis la même connexion, même à des moments différents, sont reconnus. Avant, la vérification ne voyait que deux joueurs connectés en même temps. Une adresse partagée par plus de 6 comptes (proxy, réseau public) est ignorée. Réglages : `anti-alt.*`.
- **Parrainage** : un double compte ne touche plus les jalons en déconnectant le parrain pendant que la recrue joue.
- **`/merci`** : plus de remerciement vers un second compte hors ligne de la même connexion.
- **PvP** : tuer en boucle son second compte (ou la même victime en moins de 2 minutes) ne fait plus avancer les statistiques. Avant, ces kills débloquaient les effets de victoire (5, 25, 100 joueurs tués), le succès *Duelliste* et les rivalités du site.
- **Duels** : une victoire contre son propre second compte ne compte plus pour *Maître d'armes*.
- **Paris** : un parieur qui a joué depuis la connexion d'un participant est écarté, même si ce participant est hors ligne.
- **Fin de saison** : la prime de 500 pièces par membre est réservée aux membres présents depuis **7 jours** (`season.member-min-days`). Remplir la guilde en tête de recrues de dernière minute ne crée plus d'argent.
- **Conquêtes** : détruire le Nexus d'une guilde jetable ne rapporte plus de points de saison (150 par conquête) ni le succès *Conquérant*. La guilde vaincue doit avoir au moins 2 membres et 3 jours d'existence (`guilds.established-*`).
- **Annexion** : le vainqueur hérite des **dettes et des créances** de la guilde vaincue. Avant, une guilde endettée se faisait conquérir par une guilde complice et le prêt était effacé.
- **Tavernes** : la maison ne joue plus contre ses propres membres (pile ou face, roulette, machine à sous). Miser contre la banque de sa guilde permettait de faire passer l'argent de la banque vers ses poches. Le bar reste ouvert à tous.
- **Rançon** : un prix « NaN » n'est plus accepté (la rançon devenait impayable et le captif restait bloqué). Même garde sur les prêts.
- **Syndicat Marchand** : le bonus de +20 % des primes de monstres compte désormais dans le plafond horaire de 4 000 pièces (il montait à 4 800).

### Correctifs
- **Bourse : dividendes** : toute l'enveloppe quittait la banque, mais seules les parts détenues par le public étaient payées ; le reste disparaissait. Seul ce qui est versé est retiré.
- **Bourse : dissolution et annexion** : les actions étaient effacées sans rien rendre. La banque de la guilde rachète maintenant les parts du public, au plus au prix payé, au prorata si elle ne suffit pas.
- **Annexion** : les traités, gares, péages et l'arbre du Nexus de la guilde vaincue sont supprimés comme pour une dissolution (plus de guilde fantôme), et le site est rafraîchi aussitôt.

### Optimisations
- **Bourse** : l'historique des cours est gardé en mémoire. `/bourse`, la page Bourse du site et la mise à jour du marché ne lancent plus de requêtes SQL sur le thread principal (deux par guilde cotée toutes les 10 minutes, une par guilde à chaque `/bourse`).
- **Contrats** : un contrat accompli est enregistré en tâche de fond (avant : 3 écritures SQL sur le thread principal). La purge des vieux contrats passe une fois par jour au lieu de toutes les 30 secondes.

## 08/11/2026 (audit)

### Sécurité : triche et duplications (audit complet)
- **Bar de la taverne : argent infini corrigé.** Commander puis se déconnecter avant la fin du service remboursait le client avec des pièces créées de rien, pendant que la banque de la taverne gardait le paiement. Le remboursement vient maintenant de la caisse de la maison.
- **Duels : le kit ne sort plus de l'arène.** Un objet du kit (armure en fer, steaks, potion…) posé dans la grille d'artisanat 2 × 2 ou tenu au curseur à la fin du duel revenait dans l'inventaire du joueur. Curseur et grille sont vidés avant la restauration ; on ne peut plus jeter ni ramasser d'objets pendant un duel ; la fenêtre est fermée avant la sauvegarde de l'inventaire (un objet au curseur n'est plus perdu).
- **Roulette russe du Nexus** : la banque doit contenir la mise de 2 000 pièces, **retenue dès la confirmation**. Avant, une banque vide jouait sans rien risquer (la défaite ne coûtait que le solde, la victoire rapportait 2 000 pièces).
- **Traduction anglaise** : elle réécrivait le nom et la description des **vrais objets** du coffre commun entre guildes et des coffres de fret quand un joueur anglophone les ouvrait. Seuls les menus sont traduits.
- **Officiers** : le plafond de 3 000 pièces par jour s'applique aussi aux **hordes** et aux **prêts** (un officier ne vide plus seul la banque) ; **effacer une dette** est réservé au chef.
- **Paris** : la limite de 1 000 pièces vaut pour le **total** misé par joueur sur un pari (répéter `/pari` la contournait).
- **Contrats** : les monstres de **générateur (spawner)**, d'œuf ou de commande ne font plus avancer les contrats « tuer » du joueur ni ceux de sa guilde (une ferme à XP les remplissait seule).
- **Tavernes** : la zone neutre ne protège plus deux joueurs **déjà en combat** (plus de refuge pour fuir un affrontement).
- **Coffre commun et boîtes de fret** : chaque modification est enregistrée au tick suivant (avant : toutes les 30 s ou à la fermeture), ce qui ferme la fenêtre de duplication après un plantage. À l'arrêt du serveur, un coffre de chargement de fret encore ouvert est rendu à son joueur (il était perdu).
- **Menu des cosmétiques** : glisser un objet dedans le faisait disparaître ; le glisser-déposer y est bloqué.

### Correctifs
- **Cellule de prison** : le captif n'y était presque jamais envoyé (la téléportation était annulée par le blocage « en combat », alors qu'un captif vient toujours de combattre). Les téléportations imposées par le jeu (cellule, retour de duel) passent.

### Optimisations
- Chat : le préfixe d'un message est calculé une seule fois (et non une fois par joueur connecté).
- Classement des fortunes (`/baltop`, site) et masse monétaire : lus sur la connexion en lecture seule, sans bloquer les sauvegardes, avec un cache de 15 s.

## 08/11/2026

### Correctif : `/merci` ne peut plus être spammé
- La réputation pesant désormais sur le cours en bourse, `/merci` est verrouillé : **les opérateurs n'y échappent plus** (ils contournaient tous les plafonds), **60 secondes** entre deux remerciements, un joueur ne reçoit **que 10 remerciements par jour**, **pas de remerciement entre membres d'une même guilde** ni entre joueurs de **même adresse IP**, et **compte d'au moins 2 jours**. Le plafond de 5 remerciements par jour et d'un par personne reste. Réglages : `reputation.*`.

## 31/10/2026

### Bourse : un vrai marché
- Le cours d'une action n'est plus « banque ÷ parts » : il **évolue sur un marché**, mis à jour toutes les 10 minutes. Il est attiré par la **valeur fondamentale** de la guilde, qui combine richesse (capitaux propres), territoire, effectif, **réputation de ses membres** (multiplicateur jusqu'à ×1,5), résultats de la saison, **force du Nexus** (niveau, défenses, vie), diversité des métiers, **Âge** de la guilde et impayés, avec un bruit aléatoire et une **humeur générale du marché**.
- **Chocs d'événements** : horde repoussée +2 %, siège gagné/perdu ±4 %, boss terrassé +3 %, Nexus détruit −35 %. Les **ordres** déplacent le cours (acheter 10 % du capital : +8 %).
- Nouvelle commande `/bourse info <guilde>` (décomposition des facteurs), variations ▲▼ sur 24 h dans `/bourse`, et une **page Bourse** sur le site avec cours, variation et mini-graphiques.
- Revente à 95 % du cours, plafonnée à 3 fois le prix payé (le marché peut maintenant vraiment monter). Réglages : `bourse.*`, `bourse.weights.*`.

## 30/10/2026 (tavernes)

### Taverne : conditions de construction et quatre jeux
- Pour déclarer une taverne, le chunk doit contenir **un coffre vide, un tonneau (barrel) et un toit** au-dessus des deux.
- `/taverne` ouvre un **menu de jeux**, tous contre la banque de la guilde propriétaire : **pile ou face**, **le bar** (tirage de nourriture, soupes suspectes et *pintes de Kastell rouge* à nausée ; pomme dorée 1 %, enchantée 0,0001 %), **roulette européenne** (rouge/noir, pair/impair, manque/passe, douzaines, numéro plein) et **machine à sous** (jusqu'à ×50). La mise maximale s'adapte aux fonds de la banque (1 000 au plus).
- Les tavernes déjà déclarées gardent leur zone neutre mais n'ouvrent leurs jeux qu'une fois les conditions réunies.

## 30/10/2026 (dissolution)

### Correctif : une guilde dissoute disparaît du site
- Le site est **reconstruit aussitôt** à la dissolution (au lieu d'attendre le prochain rafraîchissement). Les **traités, propositions, préavis, gares, péages et relations ferroviaires** de la guilde dissoute sont supprimés : ils laissaient une guilde fantôme dans le réseau diplomatique. Le site ignore en plus tout lien vers une guilde qui n'existe plus.

## 30/10/2026 (roulette)

### Roulette russe du Nexus : un vrai 50/50
- Les enjeux sont maintenant **symétriques** : **pile** = +1 000 PV max et +2 000 pièces ; **face** = -1 000 PV max, -1 500 PV, -2 000 pièces de la banque (dans la limite de son solde) et la horde de pillards. Le plafond de bonus et l'ancien malus asymétrique sont supprimés ; les PV max ne descendent jamais sous 1 000 et le Nexus survit à 1 PV. Délai de 72 h conservé.

## 30/10/2026 (Nexus mobile)

### Déplacer le Nexus après un changement de spécialisation
- Chaque **changement de spécialisation** donne à la guilde le droit de **déplacer son Nexus une fois**, pendant 7 jours (`nexus.relocation-days`), avec **`/nexus move`** (officiers, là où l'on se tient, dans le territoire de la guilde). Les règles de pose s'appliquent (Atlantes : dans l'eau, Nexus accessible…). On peut désormais passer Atlante avec un Nexus à sec, puis le déplacer dans l'eau ; sans Nexus immergé, les Atlantes n'ont aucun bonus. La **vie et les défenses sont conservées** ; impossible pendant un raid, un siège ou 5 minutes après une attaque. En cas de refus, l'ancien Nexus reste en place.

## 30/10/2026 (Atlantes)

### Eau autour du Nexus
- Dans le chunk du Nexus d'une guilde **Atlante**, on peut poser de l'eau (blocs, seaux, distributeurs) et l'eau peut couler. La lave et l'obsidienne restent interdites.

## 30/10/2026 (péages)

### Péages ferroviaires pour toutes les guildes
- **Toutes les spécialisations** peuvent fixer un péage, jusqu'à **10 pièces** ; le **Syndicat Marchand** jusqu'à **100** (`rail.max-toll`, `rail.max-toll-merchant`). Un péage déjà fixé est plafonné à la nouvelle limite.

## 30/10/2026 (duels)

### Équipement de duel
- Les deux duellistes reçoivent le même équipement : armure en fer complète, épée et hache en fer, bouclier, arc, 16 flèches, 64 steaks et 1 potion de soin instantané. Leur inventaire d'origine est toujours sauvegardé puis rendu.

## 30/10/2026 (fret)

### Train de fret : plusieurs doubles coffres, livraisons publiques
- Un convoi peut transporter **plusieurs doubles coffres** selon l'Âge de la guilde : **Âge 2 : 1, Âge 3 : 2, Âge 4 : 3, Âge 5 : 5, Âge 6 : 10** (`rail.freight.chests-by-age`). Après chaque coffre, des boutons cliquables proposent **[+ COFFRE]**, **[ENVOYER]** ou **[ANNULER]** ; les frais sont comptés par coffre rempli.
- Les marchandises arrivent dans la **boîte de la gare d'arrivée, ouverte à tous les joueurs présents** (`/station fret recuperer [numéro]`, jusqu'à 30 coffres de 54 emplacements) : le fret sert d'**échange entre guildes**. La guilde propriétaire de la gare est prévenue. Si la gare d'arrivée a disparu, le fret revient à la gare de départ. Les anciennes boîtes par guilde sont fusionnées.
- À savoir : n'importe qui à la gare peut tout prendre, y compris sur une gare de sa propre guilde.

## 30/10/2026

### Correctif : coffre de fret
- **Impossible de déposer des objets dans le coffre de chargement** : le menu partageait le type de fenêtre des menus à boutons, dont tous les clics sont annulés. Il est maintenant un vrai coffre.

### Sécurité et équilibre (audit)
- **Fret** : la boîte de livraison est un **inventaire partagé unique** en mémoire (plus de duplication quand deux officiers l'ouvrent, ni de livraison écrasée) ; les écritures passent par un fil unique et la suppression du convoi et le dépôt en boîte se font dans **une seule transaction** (plus de double livraison après un plantage). Recherche des joueurs proches toutes les 10 ticks.
- **Roulette russe** : bonus de PV max plafonné (3 000 cumulés), défaite plus coûteuse (−500 PV max de bonus, −1 000 pièces), délai de 72 h.
- **Trêve** : elle interdit aussi d'attaquer un Nexus (arme, pioche, siège), de lancer une horde et de piller un convoi.
- **Paris** : écartés les guildes liées par traité, les adresses IP identiques à celle d'un participant et les comptes récents ; mise maximale 1 000.
- **Raids factices** : repousser une horde de moins de 12 monstres ne rapporte plus d'XP de Nexus, de points de saison ni de succès. En raid, seuls les monstres de la horde et le TNT de la guilde attaquante détruisent la base ; les explosions de blocs restent bloquées pour un tiers.
- **Déguisement** : on ne peut plus se déguiser en pseudo d'un joueur du serveur (utiliser la guilde ou un compte étranger) ; les commandes cherchent les joueurs par nom réel (jamais par faux nom).
- **Nexus** : pose refusée sous plus de 3 blocs de roche (impossible à atteindre en siège). **Étendard de siège** : espace libre sur sol solide, jamais sur le territoire d'une tierce guilde, vérifié avant le paiement. **Arènes de duel** : une plateforme par duel (6 simultanés), construite seulement si la zone est vide.
- **Bourse** : capitaux propres (banque − dettes nettes) au lieu de la banque seule, délai de détention de 24 h, revente plafonnée à 1,5× le prix payé.
- **Tribunal** : seules les guildes établies (Nexus, 2 membres, 3 jours) comptent.
- **Élections du site** : confirmation en jeu avec l'adresse du demandeur (hameçonnage), un compte par connexion et par catégorie, comptes récents exclus, `/webvote optout`, catégories réglables et élections désactivables, instantané en cache 8 s.
- **Site** : têtes limitées aux joueurs connus (file bornée, caches bornés), page 404 anglaise mise en cache, index sur `players(name)` et `players(coins)`, `X-Forwarded-Proto` lu seulement derrière un proxy de confiance, **port par défaut 8080** (80 demande des droits root sous Linux ; les serveurs existants gardent leur `web.port`).
- **Optimisations** : sauvegardes de duel gardées en mémoire (plus de requête sur le thread principal), derniers tirages de roulette chargés au démarrage.

### Points inchangés
- Un raid exige toujours un défenseur connecté sur ses terres (règle voulue, le siège la contourne) ; le soin du Nexus reste bloqué pendant les attaques de joueurs.

## 29/10/2026

### Boss mondial refondu
- **Un boss différent chaque semaine** (Seigneur des Cendres, Gardien de la Forêt, Reine des Glaces), avec un bonus de +25 % de dégâts pour un métier (Nain, Rôdeur, Forgeron).
- **PV et dégâts adaptés** au nombre de joueurs proches à l'éveil (300 PV par joueur, 400 à 1 000 PV).
- **Trois phases** (gardes spectraux à 75 %, onde de choc à 50 %, enragement à 25 %) avec une barre qui change de couleur, et **attaques télégraphiées** (cercle de particules pendant 3 s avant chaque coup de zone).
- **Mode héroïque** après la première victoire du serveur ; **bonus de 500 pièces pour la guilde** du meilleur combattant, nom gravé au **Panthéon** du site.
- **Compte à rebours de 2 minutes** avec titre plein écran, cor, distance et direction depuis chaque joueur.

### Tribunal des guildes et trêve
- `/vote` : chaque lundi, les guildes élisent une règle pour la semaine (taxe de passage, bonus de construction, marché libre, chasse ouverte, trêve prolongée).
- **Trêve hebdomadaire** : une heure sans PvP le vendredi et le samedi à 21 h (`truce.*`).

### Combats, jeux et économie
- **Duels d'honneur** (`/duel`) en arène neutre, inventaire sauvegardé, mise, sans conséquence diplomatique ; **paris** (`/pari`) sur les raids et les duels (taxe de 5 %).
- **Tavernes** (zones neutres, sans PvP ni armes) pour le Syndicat Marchand et l'Enclave Champêtre, avec un **pile ou face** en interface.
- **Roulette russe du Nexus** (`/nexus gamble`).
- **Guerres formelles** (`/siege`) : étendard de siège, préavis de 24 h, créneau, Nexus attaquable à la pioche ou à l'arme lourde.
- **Bourse des guildes** (`/bourse`, Âge 4) : parts, dividendes sur les bénéfices.
- **Rançon** : cellule de prison de la guilde (`/rancon cellule`) ; les alliés peuvent délivrer le captif en agissant sur le bloc.
- Nouvelle spécialisation **Atlante** (Nexus immergé, atouts aquatiques dans l'eau, Lenteur hors de l'eau).

### Nexus et rails
- **Arbre technologique du Nexus** : expérience (hordes repoussées, ressources sacrifiées avec `/nexus sacrifice`), 13 défenses à débloquer **définitivement** en sacrifiant des objets ; nouvelles défenses (tirs de shulker, warden, évocateur, gardien, gardien ancien, blaze, ghast, essaim d'abeilles) qui exigent d'avoir tué le mob dans le chunk du Nexus (le golem aussi). Les pièges achetés et consommés disparaissent.
- **Train de fret** : wagonnet à coffre autonome (54 emplacements, Âge 2) qui suit les rails de gare en gare (4 à 20 min selon la distance), pillable sur le territoire d'une guilde sans traité.

### Site et succès
- **Élections hebdomadaires en ligne** (`/votes`) avec revendication du pseudo par un code tapé dans le chat et un cookie ; page **Panthéon** (boss, sièges, Tribunal, titres).
- **Succès de superficie** (16 à 2 048 chunks) et neuf nouveaux succès difficiles.
- `/game reset` efface aussi toutes ces nouveautés.

### À savoir
- Les nouveaux messages de jeu ne sont pas tous traduits par `/english` ; le site (hors scripts) l'est par le dictionnaire.
- Non testé sur un serveur réel : la compilation est vérifiée, pas le comportement en jeu.

## 28/10/2026 (golem)

### Correctif
- Le **golem gardien** du Nexus ne s'en prend plus jamais à un membre de sa guilde, même si celui-ci le frappe : il ne le cible pas et ne lui inflige aucun dégât. Même protection pour les joueurs liés à la guilde par un traité et pour un espion déguisé en l'un de ses membres.

## 28/10/2026

### Opérateurs sans délai d'attente
- Les joueurs **op** ne sont plus soumis aux délais d'attente : déguisement, appel à l'aide, protection d'une guilde après un raid (quand l'op lance la horde), soin du Nexus (délai de 30 s et blocage après une attaque), changement de métier, délai entre deux changements de spécialisation, recherche de lignes de train, `/merci` (une fois par jour et par personne, plafond quotidien) et délai anti-farm des primes PvP.
- Réglable avec `admin.ops-bypass-cooldowns` dans `config.yml` (`true` par défaut).

## 27/10/2026 (skins hors ligne)

### Correctif : déguisement et têtes sur un serveur hors ligne (Velocity, BungeeCord)
- Un serveur en mode hors ligne ne peut pas interroger Mojang par lui-même, donc `/deguisement <Pseudo>` répondait « skin introuvable ». Les skins passent maintenant par un service dédié (`SkinLookup`) : le **skin transmis par le proxy** à la connexion est retenu (signature comprise, aucun appel réseau pour les joueurs du serveur), et les autres comptes sont cherchés **directement auprès de l'API Mojang** (nom → identifiant → profil signé), avec un cache de 6 h.
- Les messages distinguent « le compte n'existe pas » de « Mojang injoignable depuis le serveur » (aucune pièce débitée dans les deux cas). La casse exacte du compte est reprise.
- Les **têtes du site** utilisent le même service.
- À savoir : pour que les skins des joueurs du serveur soient connus, le proxy doit transmettre les profils (Velocity : `player-info-forwarding-mode = "modern"`).

## 27/10/2026 (têtes et reset)

### Correctifs
- **Têtes des joueurs sur le site** : la cause la plus probable était la limite de requêtes du site (60 par 10 s et par adresse) : une page de joueurs demande des dizaines d'images d'un coup et recevait des réponses 429, donc des images cassées. Les têtes et ressources ont maintenant leur propre plafond, 20 fois plus large, et se chargent à la demande (`loading="lazy"`). Le skin est retenu dès la connexion du joueur (aucun appel à Mojang pour les joueurs du serveur, même derrière un proxy BungeeCord) ; pour les autres, la recherche Mojang force le mode en ligne. Le visage de remplacement est désormais écrit en Java pur (plus de dépendance à l'interface graphique, absente de certains JRE). Si le serveur ne peut pas joindre Mojang ou n'a pas le module d'images, un avertissement unique est écrit dans la console.
- **`/game reset` remet vraiment tout à zéro** : en plus des guildes, Nexus, fortunes et claims, il efface maintenant les **succès et statistiques des joueurs**, les contrats du jour et de guilde, la **réputation**, les parrainages, les **cosmétiques** (débloqués, achetés, équipés), les prêts, les délais de spécialisation, la saison et la championne, ainsi que le journal, les courbes, les Âges et les rivalités du **site web**, qui est reconstruit aussitôt. Les raids et événements en cours sont arrêtés et les déguisements tombent (skins rendus). Seules les préférences de langue sont conservées.

## 27/10/2026 (performances)

### Optimisations (audit de lag)
- **Site** : les noms de guildes et de joueurs protégés de la traduction sont indexés par première lettre (plus de parcours de toute la liste pour chaque texte) ; fiches et pages anglaises construites à la demande ; rafraîchissement par défaut à **30 s** (15 s avant).
- **Base de données** : une seconde connexion en **lecture seule** (mode WAL) : les lectures n'attendent plus les sauvegardes. L'**hégémonie** est recalculée en tâche de fond toutes les 30 s et lue en mémoire par le tableau de bord, le menu des hordes et les cooldowns ; le délai de changement de spécialisation est en mémoire ; le **coffre commun** se charge en tâche de fond à la première ouverture ; supprimer une annonce du marché n'attend plus la base.
- **Surbrillance des claims** (`/guild claim show`) : seuls les bords extérieurs sont dessinés, un point tous les 4 blocs, une fois par seconde, rayon de 2 chunks (quelques dizaines de particules au lieu de milliers).
- **Entonnoirs** : plus d'écouteur `InventoryMoveItemEvent` (Paper garde l'optimisation de tous les entonnoirs) ; la restriction de l'alambic alimenté par entonnoir s'applique à la fin du brassage.
- **Nexus** : filtre O(1) par chunk avant toute vérification (liquides, pistons, casse de blocs, explosions) ; tâche périodique sans analyse d'entités ni particules quand aucun joueur n'est à 40 blocs (sauf raid) ; ennemis calculés une seule fois par passage (fin du coût en O(E²)) ; retour visuel, sonore et effets de spécialisation des coups limités à **une fois par seconde par guilde** (les dégâts comptent toujours à chaque coup) ; loups de garde supprimés après 5 minutes et plus d'accumulation.
- **Potions de métier** : durée 11 s (plus de clignotement d'icône) et renouvelées seulement quand elles s'épuisent (plus un paquet toutes les 2 s) ; le filet de sécurité du Netherite ne passe plus qu'une fois sur cinq.
- **Mobs de raid** : chemin recalculé toutes les 6 s au lieu de 2 s ; message « Sapeur détonateur » réservé à la guilde attaquée.
- **Blocs posés par les joueurs** : marques gardées en mémoire par chunk (ensemble) et écrites au déchargement, toutes les 5 minutes et à l'arrêt, au lieu de recopier un tableau à chaque pose et à chaque casse.
- **Traduction du jeu** : les traductions déjà faites sont mémorisées (tableau de bord, menus).
- **Fuites de mémoire** : cosmétiques (plus de position gardée pour les joueurs déconnectés ; seuls les joueurs en ligne sont parcourus), délais de déguisement, immunités de rançon, invitations de guilde expirées et statistiques de primes sont purgés.

## 27/10/2026 (marché noir)

### Marchand du Marché noir : bien plus dur
- **Chaque offre est verrouillée après un seul achat** (un exemplaire pour tout le serveur), et **chaque joueur ne peut faire qu'un seul échange** par apparition.
- **Prix multipliés** : pomme dorée enchantée 96 diamants (24 avant), totem 48 (14), 2 coquilles de shulker 32 (8), disque Pigstep 64 (16), corne de chèvre 40 (10), élytres 64 diamants + 2 lingots de Netherite (40 diamants). Pas de réduction de prix.
- **Seulement 3 offres** tirées au hasard parmi les 6 à chaque apparition.
- Réglable avec `events.black-market.offers` et `events.black-market.price-multiplier`.

## 27/10/2026

### Boss mondial (Seigneur des Cendres) : butin réduit
- **Cagnotte** de pièces : 3 000 → **1 000**, réservée à ceux qui infligent au moins **10 %** des dégâts (un coup en passant ne rapporte plus rien), plafonnée à **400 pièces** par joueur.
- **Meilleur combattant** : 8 diamants + Étoile du Nether garantie → **3 diamants** et une Étoile du Nether avec **20 %** de chance.
- **XP** lâchée : 2 000 → 500.
- Tout se règle dans `events.boss.*` de `config.yml`.

## 26/10/2026 (nuit)

### Cosmétiques
- **Titres supprimés** : plus de titre devant le nom dans le tchat.
- **Trois emplacements** : aura (autour de soi), **traînée** (derrière ses pas) et **effet de victoire** (quand on tue un joueur d'une autre guilde). Un cosmétique équipé par emplacement.
- **Quêtes** : 15 cosmétiques se gagnent avec des objectifs de jeu (contrats du jour, monstres éliminés, trajets en train, appels à l'aide, hordes repoussées ou lancées, joueurs tués).
- **Boutique du serveur** : 15 cosmétiques de 3 000 à 15 000 pièces personnelles (clic puis clic de confirmation, impossible en combat ; prix réglable avec `cosmetics.price-multiplier`).
- Menu `/cosmetique` à onglets et pages, avec la progression des quêtes et les prix.

## 26/10/2026 (soir)

### Nouveau
- **Déguisement avec skin et pseudo** : le profil du joueur est remplacé (skin rafraîchi chez tous les joueurs, nom au-dessus de la tête et dans le tchat) puis restauré à la fin. `/deguisement <guilde>` prend le skin d'un membre et un pseudonyme inventé ; **`/deguisement <Pseudo>`** prend le skin et le pseudo de n'importe quel compte Minecraft (pas forcément du serveur), et l'identité de guilde de ce joueur s'il en a une. Les pièces ne sont débitées qu'une fois le skin trouvé.
- **Cosmétiques par succès** : chaque succès débloque un aura (particules) et un titre (tchat), équipables dans le menu `/cosmetique`. L'aura secret du diamant est conservé.
- **Site** : la tête de chaque joueur remplace la lettre (récupérée et mise en cache par le serveur, aucun appel externe depuis le navigateur).

### Correctifs et optimisations
- **Site** : le script est servi sous une adresse versionnée (`app.js?v=…`) : après une mise à jour du plugin, plus aucun navigateur ni cache intermédiaire (Cloudflare…) ne garde l'ancien script, ce qui pouvait figer la frise des Âges et les filtres du réseau diplomatique. Les boutons de filtre n'apparaissent que si le script tourne.
- **Optimisations** : fiches de guilde et de joueur construites à la demande (au lieu de toutes les 15 s), pages anglaises traduites à la première demande, le Nexus ne force plus le chargement de son chunk toutes les 2 secondes, les explosions ne chargent plus de chunks, recherche du chunk d'un Nexus en O(1), hégémonie gardée 30 s, purge des vieux journaux de raids.

## 26/10/2026 (suite)

### Correctifs
- **Hégémonie économique** : la richesse d'une guilde compte désormais sa banque **plus les pièces de tous ses membres** (connectés ou non). Déplacer l'argent de la banque vers les poches, ou l'inverse, ne fait plus échapper à l'hégémonie.
- **Combat** : impossible de dépenser ou de transférer ses pièces en plein combat (achat à l'Hôtel des Ventes, `/pay`, dépôt en banque, fondation de guilde, changement de métier, déguisement, piège payé de sa poche). Le paiement d'une rançon reste possible.

## 26/10/2026

### Correctifs de sécurité (audit)
- **Duplication d'objets** : le butin doublé de l'Enclave Druidique ne vaut plus que pour les animaux d'élevage (plus d'ânes, mulets, lamas, chevaux, renards) ; le coffre commun s'enregistre dans l'ordre (un seul thread) et toutes les 30 s ; les annonces de l'Hôtel des Ventes aussi (annuler tout de suite ne laisse plus d'annonce fantôme) ; `/merci` est atomique.
- **Création d'argent** : la prime d'`/aide` est prélevée sur la banque de la guilde défendue (plus créée) ; les primes de monstres ne comptent que pour les apparitions naturelles (ni spawner, ni œuf, ni raid, ni Lune de sang) avec un plafond de 4 000 pièces par heure ; la récompense de l'Âge de Suprématie n'est donnée qu'une fois par guilde ; le parrainage exige du temps de jeu, une connexion différente et au plus 3 jalons payés par jour ; les points « repoussé » sont plafonnés par couple de guildes ; les contrats de guilde demandent 3 membres.
- **Comptes** : une seconde connexion ne remet plus le solde en arrière (le compte en mémoire n'est plus écrasé) ; les dépenses (train, rançon, déguisement, métier, fondation) sont enregistrées tout de suite ; un dépôt en banque de guilde est enregistré avec le compte du joueur dans une seule transaction ; un compte qui n'a pas pu se charger refuse la connexion au lieu de planter.
- **Combat** : le kick n'exempte plus de la sanction ; commandes d'évasion et d'argent bloquées en combat ; TNT, loups apprivoisés, potions et nuages comptent comme des coups (et démasquent un déguisé).
- **Rançon** : le totem ne protège plus de l'exécution ; un captif ne peut ni lâcher d'objets, ni ouvrir de coffres, ni se téléporter ; pas de capture entre guildes liées par traité ni deux fois de suite entre les mêmes guildes ; l'immunité n'existe qu'après paiement ; `/rancon` gère plusieurs prisonniers (nom en dernier argument).
- **Raids et Nexus** : durée maximale de 25 minutes ; un chunk déchargé ne fait plus compter la horde comme repoussée ; apparition des monstres sur un sol solide ; Nexus réservé à l'Overworld ; sans défenseur le Nexus encaisse 25 % des dégâts (plus d'immunité) ; ligne de vue et portée vérifiées ; pas de soin juste après une attaque de joueurs ; pas de départ ni d'expulsion en plein raid.
- **Claims** : entités protégées (cadres, supports d'armure, minecarts, chevaux, laisses) ; dispensers (tous seaux, boules de feu, TNT) ; zone de siège autour du Nexus (cassable par l'assaillant, et pas de Nexus muré) ; adjacence par côté ; tampon d'un chunk contre l'encerclement ; seul le chef abandonne un chunk ; plafond quotidien de dépenses des officiers.
- **Âges et métiers** : le bloc Crafter respecte l'Âge de la guilde propriétaire ; l'équipement verrouillé ne peut plus frapper ni miner ; `DIAMOND_BLOCK` n'est plus verrouillé ; quitter ou être expulsé de sa guilde expulse du Nether / de l'End si l'Âge manque ; le pic de membres de l'Âge est conservé au redémarrage ; changer de spécialisation demande un nouveau membre ayant 2 h de jeu et 7 jours d'intervalle ; les potions de niveau II jetées par un allié et les balises n'affectent plus l'Industrie Souterraine.
- **Prêts et diplomatie** : pas de dissolution avec une dette en cours ; un prêt est plafonné à 1 500 pièces par chunk de l'emprunteur ; prélèvement forcé sur la banque d'une dette en retard ; coffre commun fermé aux recrues ; l'indemnité de rupture et le tribut impayés faute de fonds deviennent une dette ; une recrue ne peut pas saboter un pacte (son coup est annulé) ; le prix du train est vérifié au clic.
- **Déguisement et site** : pseudonyme inventé (plus de faux nom d'un vrai joueur) ; messages de mort sans le vrai nom ; l'espion n'apparaît plus « en ligne » dans sa vraie guilde ; défenseurs d'un raid masqués par défaut ; `/guild info` cache les PV du Nexus d'une autre guilde ; limite de requêtes par plage IPv6 /64, proxy inverse déclaré, plus de remise à zéro globale ; serveur HTTP plus tolérant aux clients lents.
- **Divers** : `/money set` refuse les montants négatifs ; boss mondial (dégâts réels, butin dans l'inventaire du meilleur) ; Lune de sang (+25 % au lieu de +50 %) ; contrats (redstone espacée, enchantements de niveau 2 minimum).

### Nouveau
- Un cosmétique secret à découvrir, activable avec `/cosmetique`.

## 25/10/2026 (fin de nuit)

### Nouvelles mécaniques
- **Banque de guilde** (`/banque`) : prêts entre guildes liées par un traité (10 % d'intérêts, 5 jours), remboursement, pardon, **coffre commun**. Une dette impayée bloque les revendications et fait saisir un chunk par jour (jamais celui du Nexus).
- **Réputation** (`/merci <joueur>`) : un point d'honneur, une fois par jour et par personne, affiché dans le tab, sur le profil et au classement du site.
- **Parrainage** (`/parrain`) : un joueur avancé guide une recrue et gagne des pièces à son premier métier et à son premier territoire.
- **Rançon** (`/rancon`) : un coup fatal d'un joueur d'une autre guilde capture au lieu de tuer ; le ravisseur fixe un prix, libère ou exécute.
- **Revanche** : la guilde qui perd un raid a 24 h de hordes à -50 % contre le vainqueur.
- **Rattrapage** : jusqu'à +25 % sur les primes de monstres pour les guildes sous la médiane de la saison.

### Site web
- **Logo** du serveur dans l'en-tête et comme icône d'onglet.
- **Version anglaise** : bouton EN / FR ou `?lang=en`, avec le dictionnaire de `/english` (noms de guildes et de joueurs conservés, dates traduites).
- **Frise des Âges** refaite : vrai axe de temps proportionnel (une courbe en escalier par guilde), guildes masquables une à une (Tout masquer / Tout afficher), et menu déroulant par guilde avec les **prérequis du prochain Âge** déposés ou non.
- **Réputation** sur les profils, l'annuaire et un classement « Les plus honorables ».

### Site : frise des Âges
- Refonte lisible : une colonne par Âge (1 à 6, avec son nom), une ligne par guilde. Chaque Âge atteint affiche sa date, les Âges non atteints restent vides, l'Âge actuel est cerclé et ★ marque la première guilde à franchir chaque Âge.
- Avant, les points étaient placés sur une échelle de temps continue : ils se chevauchaient et rien n'indiquait ce que chaque nombre représentait. Le survol donne le délai depuis l'Âge précédent.

### Correctif traités
- Frapper le Nexus d'une guilde liée par une alliance ou une vassalité (vassal comme suzerain) rompt désormais le traité automatiquement : trahison et rivalité, comme pour un pacte. Avant, seul le pacte était rompu et les deux guildes restaient liées tout en se frappant.

### Site : réseau diplomatique
- Zoom et dézoom du graphe (molette, boutons + / − / Recentrer), déplacement en glissant.
- Mise en avant d'une guilde : le sélecteur atténue fortement les liaisons qui ne la concernent pas.
- Filtre par type de liaison : cliquer sur Alliance, Pacte de non-agression, Vassalité ou Rivalité dans la légende masque ou affiche ce type.
- Les vassalités ont une flèche du vassal vers son suzerain.
- L'état (zoom, guilde, filtres) est conservé pendant les mises à jour automatiques de la page.

### Correctif Enclave Druidique
- Les bêtes de garde attaquent enfin : elles étaient créées « en colère » mais sans cible, donc inoffensives. Elles ciblent maintenant l'assaillant dès qu'elles apparaissent, et les bêtes déjà présentes se retournent contre lui à chaque coup porté au Nexus. Elles choisissent aussi seules l'ennemi le plus proche.

### Combat PvP
- Frapper un joueur d'une autre guilde, ou être frappé, met « en combat » pendant 15 secondes (`combat.seconds`, `combat.enabled`) avec compte à rebours dans la barre d'action.
- `/hub` est bloqué pendant le combat.
- Se déconnecter en combat est puni : le joueur meurt sur place et lâche ses objets, avec une annonce au serveur. Un kick ou un arrêt du serveur n'est pas puni.

### Nexus
- Le golem gardien et les pièges du Nexus (flammes, toile, poison, rayon du Conclave) épargnent désormais aussi les joueurs d'une guilde liée par un pacte de non-agression (comme pour l'alliance et la vassalité). Frapper le Nexus rompt le pacte avant que les défenses ne réagissent.

### Rivalités
- Une rivalité s'estompe avec le temps : raids, trahisons et morts perdent la moitié de leur poids tous les 7 jours (`rivalry.half-life-days`).
- Signer un traité (alliance, pacte, vassalité) efface la rivalité passée entre les deux guildes.
- Les morts PvP sont désormais datées ; celles d'avant cette mise à jour ne comptent plus dans les rivalités.

### Rail
- Seules les guildes **Syndicat Marchand** peuvent prélever un péage sur le rail. Les autres guildes ne font plus payer (avant, toutes appliquaient 2 pièces par défaut) et ne peuvent plus modifier le montant dans `/rail`.

### Pacte de non-agression
- Frapper un joueur de la guilde sous pacte (coup, flèche) ou son Nexus rompt désormais le pacte automatiquement : trahison (indemnité, préavis de 30 minutes, annonce, succès) et **rivalité** déclarée entre les deux guildes.

### Correctifs
- **Nexus** : l'hologramme des PV réapparaît après un redémarrage du serveur ou une reconnexion (il n'était recréé qu'au premier dégât ou soin).
- **Nexus** : après un redémarrage, le Nexus est de nouveau retrouvé à sa position (l'index était vidé au démarrage).

## 25/10/2026 (nuit, suite)

### Nouvelles mécaniques
- **Déguisement** (`/deguisement <guilde>`) : 750 pièces, 5 minutes, toutes les 30 minutes. Faux nom et étiquette dans le tchat et la liste, nom masqué au-dessus de la tête, pièges et golem de la guilde imitée sans effet. Infliger des dégâts ou frapper le Nexus démasque.
- **Saisons naturelles** (`/climat`) : printemps, été, automne, hiver, deux semaines chacune. Effets sur la pousse des cultures, l'expérience, les récoltes et les primes.
- **Bonus de diversité** : 3 à 6 métiers différents dans la guilde donnent des primes, des terres, des pièges et des contrats plus avantageux.
- **Contrat de guilde** (dans `/contrat`) : trois objectifs par jour, chacun réservé à un métier ; récompense versée à la banque.
- **Appel à l'aide** (`/aide`) : les alliés venus en renfort sont payés si la horde est repoussée.
- **Journal de guerre** (`/journal`) et **26 succès** (`/succes`), avec statistiques par joueur.

### Site web
- Nouvelles pages : journal de guerre filtrable, raids en direct, réseau diplomatique et carte des rivalités, musée des trophées et des succès (rares mis en avant), courbes d'évolution, frise des Âges, profil de chaque joueur, guide consultable avec recherche.
- Les pages se mettent à jour toutes seules (script local, autorisé par une politique de sécurité qui n'accepte que les scripts du site).
- Nouvelles API : `/api/journal.json`, `/api/raids.json`.


### Commande `/english`
- Traduit le jeu en anglais pour le joueur seul (messages, barre d'action, titres, menus, tableau de bord, livre `/guide`) ; `/francais` pour revenir. Choix mémorisé en base.
- Fonctionne avec un dictionnaire FR→EN (`lang/en.tsv`, ~1 300 fragments) : les parties dynamiques (noms, nombres) restent telles quelles.
- Pas encore traduits : barre de boss des événements, tchat, site web.

### Compatibilité Paper 26.2
- Le plugin cible maintenant Paper 26.2 et Java 25 (il visait Paper 1.20.4 / Java 17 et ne pouvait pas fonctionner sur un serveur 26.2).
- Constantes d'API renommées (effets de potion, attributs, particules, enchantements, wagonnet TNT).
- Un objet de `config.yml` qui n'existe plus dans cette version est signalé dans la console au lieu d'être ignoré en silence.

### Anti « lava cast » et inondations
- Lave et eau ne passent plus d'un territoire à un autre, y compris pendant un raid (avant, l'exception de raid laissait inonder la cible).
- Un distributeur ne peut plus verser un seau de lave ou d'eau sur le territoire d'une autre guilde.
- Impossible de vider un seau de lave à moins de 5 blocs d'un joueur hors guilde et hors traité.

### Livre `/guide` réécrit
- 30 pages alignées sur le jeu actuel : démarrage, 6 métiers, guildes et terres, 6 spécialisations, Nexus et pièges, raids, Âges, argent, traités, train, événements, saisons, site web, commandes.
- Sommaire cliquable (clic = saut au chapitre) ; le livre s'ouvre directement et tombe au sol si l'inventaire est plein.

## 25/10/2026 (soir)

### Pièges du Nexus rééquilibrés
- **Foudre** : 15 dégâts à *chaque* coup (un joueur mourait en 2 coups) → 4 cœurs, au plus un éclair toutes les 5 s par joueur.
- **Brasier** : 2 cœurs toutes les 2 s + brûlure de 5 s → 1 cœur toutes les 2 s + brûlure de 3 s.
- **Toile** : Lenteur III + Cécité permanentes → Lenteur II seule.
- **Brume** : Poison II → Poison I.
- Les pièges ne visent plus les alliés (traité), ni les joueurs en créatif ou spectateur.
- **Golem Gardien** : reconstruit 5 min après sa mort tant que le piège est armé, et supprimé quand le piège est consommé (il restait avant indéfiniment).
- La documentation indiquait que les pièges restaient armés indéfiniment : ils sont en fait consommés à la fin de la prochaine horde (corrigé dans les README).

### Événements
- Un événement tous les 1 à 2 jours (au lieu de 45 à 90 minutes). L'échéance est conservée en base : un redémarrage ne la remet plus à zéro.

## 25/10/2026

### Documentation
- README réécrit pour être plus simple à lire (français et [anglais](README.en.md)), avec une partie dédiée aux administrateurs.
- Quantités des Âges 3 à 5 corrigées (elles ne correspondaient plus à `config.yml`) et 6ᵉ spécialisation (Rôdeur Solitaire) documentée.
- Textes du menu `/guild spec` corrigés : le Syndicat Marchand n'a pas de taxe à l'Hôtel des Ventes (au lieu de « +25 % ») et le rayon du Conclave frappe toutes les 2 secondes.

### Corrections
- `/money` était réservé aux administrateurs : les joueurs peuvent maintenant voir leur solde (les sous-commandes restent réservées aux administrateurs).

### Site web (PR #6 et #7)
- Site public en lecture seule lancé avec le plugin (port 80 par défaut) : accueil, classement des guildes, fiche de guilde, joueurs, API JSON.
- Design moderne : thème clair/sombre, cartes arrondies, avatars colorés, médailles, responsive.
- Sécurité : pages pré-rendues, limite de requêtes par IP, file d'attente bornée, aucune coordonnée, joueurs en vanish masqués.

### Traités entre guildes (PR #5)
- Alliance, pacte de non-agression et vassalité (`/traite`), avec indemnité et préavis en cas de trahison.
- Pas de raid entre guildes liées, trains gratuits et pas de dégâts entre alliés (potions comprises).
- Correctifs de sécurité : rupture atomique (plus de double indemnité), annulation réservée aux officiers.
- Tableau de bord (`/hud`) optimisé : il n'est mis à jour que si son contenu change.

### Réseau ferroviaire (PR #4)
- Gares (`[Gare]`), voyage instantané le long des rails (`/station`), péages et relations entre guildes (`/rail`).

### Gameplay (PR #3)
- Contrats quotidiens, événements serveur (lune de sang, météorites, marché noir, boss mondial), saisons et mémorial, tableau de bord.

### Fonctionnalités manquantes et sécurité (PR #1 et #2)
- **Arcaniste** : +15 % de dégâts subis en mêlée (attaques directes uniquement).
- **Forgeron** : enclumes, meules et hauts-fourneaux ne sont fabricables que par les Forgerons jusqu'à l'Âge 3 (leur usage reste libre).
- **Enclave Champêtre** : reproduction animale ×3 ; les armures en Netherite sont retirées automatiquement.
- **Industrie Souterraine** : potions de niveau II refusées.
- **Siège de Pillards** : 1 Ravageur sur 6 et 1 Vindicateur sur 3.
- **Syndicat Marchand** : les 10 % de dividende sont prélevés sur la prime du joueur (plus de création d'argent).
- Protections de claim complétées (pistons, fluides, feu, chorus, entités), dupe des bonus de minage corrigé, Nexus impossible à reposer, quotas d'Âge basés sur le maximum de membres, limite de 10 membres, invitations qui expirent.
- Cooldowns de raid et pièges sauvegardés en base (survivent aux redémarrages).
- Sauvegarde périodique en une seule transaction SQLite.
