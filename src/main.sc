patterns:
    $hello = (start)

theme: /
    state: Hello
        q!: $hello *
        a: Слушаю.

    state: Dedushka
        q!: (алахуакбар|аллахуакбар|алаху акбар|аллаху акбар|аллах акбар)
        a: Включаю музыку.
        audio: https://content-smi.sberdevices.ru/10059878/10059877/Q7zFAvHNV0OJLhDV.wav || name = "dedushka.wav", source = "user"

    state: Applause
        q!: аплодисменты
        audio: sm-sounds-human-cheer-1 || name = "Аплодисменты", source = "library"

    state: MusicCheck
        q!: проверка музыки
        a: Проверяю музыку.
        audio: https://content-smi.sberdevices.ru/10059878/10059877/gU1aeWQkKlpIOt41.wav || name = "dedushka-5s.wav", source = "user"
