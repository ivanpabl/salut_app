patterns:
    $hello = (start)

theme: /
    state: Hello
        q!: $hello *
        a: Слушаю.

    state: Dedushka
        q!: (алахуакбар|аллахуакбар|алаху акбар|аллаху акбар|аллах акбар)
        a: Включаю музыку.
        audio: https://content-smi.sberdevices.ru/10059878/10059877/YoUBtAvYlJEE52JG.wav || name = "dedushka-60s.wav", source = "user"

    state: Applause
        q!: аплодисменты
        audio: sm-sounds-human-cheer-1 || name = "Аплодисменты", source = "library"

    state: MusicCheck
        q!: проверка музыки
        a: Проверяю музыку.
        audio: https://content-smi.sberdevices.ru/10059878/10059877/gU1aeWQkKlpIOt41.wav || name = "dedushka-5s.wav", source = "user"

    state: MusicCheck10
        q!: (десять|10) секунд
        a: Проверяю музыку.
        audio: https://content-smi.sberdevices.ru/10059878/10059877/Fd2EAFzWiBEdv24F.wav || name = "dedushka-10s.wav", source = "user"

    state: MusicCheck20
        q!: (двадцать|20) секунд
        a: Проверяю музыку.
        audio: https://content-smi.sberdevices.ru/10059878/10059877/poPcz0FyzR825IDJ.wav || name = "dedushka-20s.wav", source = "user"

    state: MusicCheck30
        q!: (тридцать|30) секунд
        a: Проверяю музыку.
        audio: https://content-smi.sberdevices.ru/10059878/10059877/GuYd6mpc06aP17wq.wav || name = "dedushka-30s.wav", source = "user"

    state: MusicCheck60
        q!: (шестьдесят|60) секунд
        a: Проверяю музыку.
        audio: https://content-smi.sberdevices.ru/10059878/10059877/YoUBtAvYlJEE52JG.wav || name = "dedushka-60s.wav", source = "user"
