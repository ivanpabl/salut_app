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

    state: Eva
        event!: noMatch
        script:
            var evaText = String($request.query || "").trim();
            var evaAnswer = "Не удалось связаться с Евой.";
            try {
                var evaKey = typeof EVA_TOKEN !== "undefined" ? EVA_TOKEN : "";
                if (!evaText || evaText.charAt(0) === "/") {
                    evaAnswer = "Повтори, пожалуйста.";
                } else if (!evaKey) {
                    evaAnswer = "Не вижу токен Евы в настройках сценария.";
                } else if (evaText.length > 600) {
                    evaAnswer = "Попробуй сказать покороче.";
                } else {
                    var evaResult = $http.query("https://cure-salvage-pavilion.ngrok-free.dev/eva", {
                        method: "POST",
                        headers: {"Content-Type": "application/json", "Authorization": "Bearer " + evaKey, "ngrok-skip-browser-warning": "1"},
                        body: {text: evaText},
                        dataType: "json",
                        timeout: 9500
                    });
                    if (evaResult.isOk && evaResult.data && typeof evaResult.data.answer === "string" && evaResult.data.answer.trim()) {
                        evaAnswer = evaResult.data.answer;
                    } else if (evaResult.status == 401) {
                        evaAnswer = "Сервер Евы отклонил токен.";
                    } else if (evaResult.status == 504 || evaResult.error === "Read timed out") {
                        evaAnswer = "Ева не успела ответить. Попробуй ещё раз.";
                    } else if (evaResult.status == 503) {
                        evaAnswer = "Ева пока занята.";
                    }
                }
            } catch (evaError) {
                evaAnswer = "Ошибка при обращении к Еве.";
            }
            $reactions.answer(evaAnswer);
