patterns:
    $hello = (start)

theme: /
    state: Hello
        q!: $hello *
        a: Слушаю.

    state: Dedushka
        q!: (алахуакбар|аллахуакбар|алаху акбар|аллаху акбар|аллах акбар)
        audio: https://content-smi.sberdevices.ru/10059878/10059877/Q7zFAvHNV0OJLhDV.wav || name = "dedushka.wav", source = "user"
