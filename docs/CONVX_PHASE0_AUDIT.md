# Phase 0 Audit (Convx)

- Playback service: `app/.../playback/MusicService.kt` real Media3 MediaLibraryService, crossfade + DJ engine.
- Crossfade/AutoMix: `CrossfadeController.kt` + `playback/dj/DjEngine` real; stems/Demucs not present (added scaffold).
- Now Playing UI: `ui/player/Player*.kt` rich Compose; two styles not yet selectable (added `NowPlayingStyle`).
- Lyrics: `feature/lyrics` BitChord-based providers already (BetterLyrics, LyricsPlus, SimpMusic, BiniLyrics, lrc.red, Unison, KuGou, LRCLIB, Genius); LRCLIB UA uses Convx app name.
- Queue UI: `ui/player/Queue.kt` exists; Mix overview not yet (added skeleton).

Real vs stub: playback/crossfade/lyrics real; Demucs + Mix overview new scaffolds; Now Playing style toggle scaffold.
