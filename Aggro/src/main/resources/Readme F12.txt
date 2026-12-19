Configuration de la touche F12 dans Eclipse (voir aussi README.md)

Créer une tâche "External tool" (Run > External Tools > External Tools Configurations... > Program).

Sous Linux / macOS (un JDK est nécessaire ; aggro.sh compile Aggro si besoin) :
  Location :          ${workspace_loc:/Aggro}/aggro.sh
  Working directory : ${workspace_loc:/Aggro}
  Arguments :         ${selected_resource_loc}

Sous Windows : copier d'abord les jars dans le projet en sélectionnant pom.xml -> Run as -> Maven install, puis :
  Location (selon son path java, utiliser javaw plutôt que java) :
                      C:\Program Files\Eclipse Adoptium\jdk-21.0.1.12-hotspot\bin\javaw.exe
  Working directory : ${workspace_loc:/Aggro}
  Arguments :         -classpath ${workspace_loc:/Aggro/target/classes};${workspace_loc:/Aggro/target/dependency}\* pro.juin.aggro.Aggro ${selected_resource_loc}

Puis associer F12 à "Run last launched External Tool" (Preferences > General > Keys).

Test de non-régression d'Aggro et de Tools : ./aggro.sh --check (ou lancer AggroCheck depuis Eclipse).
