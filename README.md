# jimenez_marce_manel_DI03_Tasca

Component JavaBean reutilitzable d'un **Rellotge Digital** amb alarma configurable i esdeveniments personalitzats, desenvolupat a NetBeans per a la tasca **DI03**, acompanyat d'un formulari de prova (`ProvaRellotge`).

## Estructura del projecte

```text
jimenez_marce_manel_DI03_Tasca/
├── dist/                   # Fitxer .jar compilat del component
├── nbproject/              # Configuració del projecte a NetBeans
├── src/
│   ├── provarellotge/       # Formulari de prova (JFrame)
│   │   └── ProvaRellotge.java
│   └── rellotgedigital/    # Component reutilitzable, interfície i esdeveniment
│       ├── AlarmaEvent.java
│       ├── AlarmaListener.java
│       └── RellotgeDigital.java
├── test/
├── build.xml
├── manifest.mf
└── README.md
