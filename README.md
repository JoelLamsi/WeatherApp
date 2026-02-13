## Mitä Retrofit tekee?

Kyseinen sovellus muodostaa yhteyden avoimeen API-rajapintaan `openweathermap.org`. Retrofit on kirjasto,
joka tekee näiden HTTP verkkopyyntöjen muodostamisesta palvelimelle helppoa Kotlin sovelluksessa.

## Miten JSON muutetaan dataluokiksi?

Avoimesta sää-rajapinnalta tuleva data tulee **JSON (Javascript object notation)** muodossa, jota 
on yksinkertainen käsitellä **(Serialize)** sovelluksessamme käyttötarkoituksempaan muotoon, ja
jonka kentät soveltuvat dataluokkaan. Gson auttaa tässä Jsonin kesittelyssä Kotlin Objecteiksi. 
Tavallinen Json käsittelijä toimisi myös. Koodia täytyy vaan kirjoittaa enemmän, joka on myös alttíimpaa
virheille.

Tässä soveluksessa halutaan rajapinnalta säätiedot, jotka ovat: lämpötila, "Tuntuu kuin"-lämpötila, 
kosteus ja ilmanpaine. Esimerkiksi "Tuntuu kuin" muuttujan nimi käsitellään soveliampaan muotoon. 
Olennaista on myös että säätiedot täytyy käsitellä taulukoksi.

## Miten coroutines toimii tässä?

Kun sovelluksessa on verkkoyhteyden luonnin kaltainen toiminnalisuus, jossa verkkoyhteydestä riippuen
mahdollistaa suhteellisia viiveaikoja, on hyvän tapaista käsitellä asia siten ettei sovelluksen käyttö
esty viiveen ajaksi. ViewModelin `viewModelScope.launch` lohko käynnistää **coroutine** -tehtävän, jossa
HTTP-pyyntö API-rajapintaan luodaan taustalla ajettavaksi prosessiksi.

API-kutsu on määritetty `suspend fun` -funktioksi, jotta coroutine osaa käsitellä rajapinnalta tulevan 
vastauksen asynkronisesti.

## Miten UI-tila toimii?

ViewModelissa on määritelty muuttuja `weatherState: StateFlow<Result<WeatherResponse>>`, joka voi olla
tiloissa `Idle`, `Loading`, `Success` ja `Error`. UI piirtäminen taphtuu näiden tilojen mukaan kun muutos havaitaan.
Tällä tavalla saadaan piirettyksi latausspinneri kun säätietoja ladataan. Kun säätiedot on haettu piiretään
tulokset `WeatherContent` komponentilla.

## Miten API-key on tallennettu?

API-avain on tallennettuna paikalliseen määrittelytiedostoon `local.properties`, joka `.gitignore`:ssa on
oletuksena määritetty menemästä kehityshallintajärjestelmään julkisesta näettäväksi. 