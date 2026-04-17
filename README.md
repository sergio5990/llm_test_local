# Проект для тестирования локального способа использования ИИ агенотв для написания кода.

сравнение локальных моделей в режиме чата и с агентами



План теста

### Проход 1
1. даем ии в чате/агента задачу на рефакторинг
2. замеряем время выполнения
3. делаем оценку результата работы другим ai через чат (deep seek)

### Проход 2
4. просим модель саму проревьюить результаты
5. просим устранить то что она нашла
6. замеряем время выполнения
7. делаем оценку результата работы другой ai через чат (deep seek)

### Проход 3
8. даем модели замечания от нашего оценщика
9. замеряем время
10. делаем оценку результата работы другой ai через чат (DeepSeek)
11. фиксируем общее время работы


## Результаты замеров в режиме чата


| модель                                    | скорость гена | время  1 | оценка1 | время review | время 2 | оценка 2 | время 3 | оценка 3 | время 1+r+2+3 |
|-------------------------------------------|---------------|----------|---------|--------------|---------|----------|---------|----------|---------------|
| qwen3-coder-30b-a3b-instruct-4bit-gguf    | 52-64 t/s     | 37s      | 1       | 0            | 35s     | 1.5      | 86s     | 8.5      | 2:38          |
| qwen3-coder-30b-a3b-instruct-mlx@4bit     | 56-73         | 23s      | 1       | 0            | 24s     | 1        | 82s     | 8.5      | 2:09          | 
| qwen3-coder-30b-a3b-instruct-mlx@5bit     | 49-64 t/c     | 29s      | 2       | 0            | 38s     | 2.5      | 91s     | 9        | 2:38          | 
| qwen3-coder-30b-a3b-instruct-mlx@6bit     | 44-59  t/c    | 27s      | 1.5     | 24           | 32s     | 1.5      | 91s     | 9        | 2:54          |
| qwen3-coder-next-reap-48b-a3b-oq3.5       | 54-62 t/c     | 46s      | 1       | 42 s         | 47s     | 1.5      | 77s     | 8.5      | 3:32          |
| Qwen3.5-27B-4bit  (th)                    | 14-15 t/c     | 589s     | 5.5     | 160 s        | 554s    | 9        | 469s    | 9.5      | 29:32         |
| Qwen3.5 9B 4bit  (th)                     | 39-45 t/s     | 234s     | 1       | 84s          | 82s     | 2        | 587+s   | 2        | 16:27         |
| qwen3.5-35b-a3b-4bit (th)                 | 69-77 t/s     | 91s      | 3       | 89s          | 70      | 3        | 93s     | 10       | 5:43          |
| qwen3.5-35b-a3b-claude-4.6-opus-4bit (th) | 55-64 t/s     | 62s      | 3       | 46s          | 81      | 3        | 91      | 9        | 4:40          |
| nvidia-nemotron-3-nano-30b-a3b (th)       | 81-89 t/s     | 47s      | 3       | 32s          | 48s     | 3        | 71s     | 6        | 3:18          | 
| gemma-4-26b-a4b-it-gguf (th)              | 46-48 t/s     | 42s      | 2.5     | 21s          | 37s     | 8        | 43s     | 10       | 2:23          | 
| -------------------                       | --------      | -----    | -----   | ----------   | ------  | ------   | ------  | ------   | ------        |
| qwen 3.6 plus (thinking) cloud chat       | -             | 2:51     | 5       | 1:20         | 1:50    | 5        | 2:23    | 10       | 8:24          |
| qwen 3.6 plus (fast) cloud chat           | -             | 0:38     | 2.5     | 0            | 1:04    | 4        | 1:18    | 10       | 3:00          |
| qwen 3 coder cloud chat                   | -             | 0:17     | 2.5     | 0            | 0:27    | 2        | 0:28    | 2        | 1:12          |
| deepseek (thinking) cloud chat            | -             | 0:52     | 2       | 0:52         | 0:52    | 2.5      | 1:24    | 9        | 4:00          |
| gpt cloud chat                            | -             | 0:27     | 2.5     | 0:27         | 0:32    | 2.5      | 0:34    | 10       | 2:00          |


## Результаты замеров в режиме агента


| сетап                                | агент       | модель                                | время  1  | оценка1 | время review | время 2 | оценка 2 | время 3 | оценка 3 | время 1+r+2+3 |
|--------------------------------------|-------------|---------------------------------------|-----------|---------|--------------|---------|----------|---------|----------|---------------|
| local_qwen3.5-27b-kilo_code          | kilo_code   | Qwen3.5-27B-4bit                      | 1:04:16   | 3.5     | -            | -       | -        | -       | -        | много         |
| local_nvidia-nemotron-3              | kilo_code   | nvidia-nemotron-3-nano-30b-a3b        | 10:16     | 1       | -            | -       | -        | -       | -        | много         |
| local_qwen3_coder_4bit-kilo_code     | kilo_code   | qwen3-coder-30b-a3b-instruct-mlx@4bit | 2:53      | 2       | 1:40         | 3:10    | 2.5      | 7:22    | 6        | 15:05         |
| local_qwen3_coder_5bit-kilo_code     | kilo_code   | qwen3-coder-30b-a3b-instruct-mlx@5bit | 3:47      | 2.5     | 2:36         | 5:23    | 3        | 9:34    | 7.5      | 21:20         |
| local_qwen3.5-35b-a3b-4bit-kilo_code | kilo_code   | qwen3.5-35b-a3b-4bit                  | 5:49      | 3.5     | 4:17         | 13:44   | 3.5      | 33:13   | 9.0      | 57:03         |
| local_qwen3_coder_4bit-aider         | aider       | qwen3-coder-30b-a3b-instruct-mlx@4bit | 0:28      | 2       | 0            | 0:46    | 2        | 1:36    | 9.5      | 2:50          |
| local_qwen3_coder_4bit-opencode      | opencode    | qwen3-coder-30b-a3b-instruct-mlx@4bit | 2:32      | 2       | 0:42         | 0:33    | 2.5      | 3:46    | 9        | 7:33          |
| local_gemma-4-26b-a4b-kilo_code      | kilo_code   | gemma-4-26b-a4b                       | 4:53      | 3.5     | 3:12         | 5:39    | 4.5      | 4:54    | 9        | 18:38         |
| local_gemma-4-26b-a4b-claude_code    | claude_code | gemma-4-26b-a4b                       | 1:14+2:01 | 3       | 3:30         | 4:36    | 6.0      | 9:53    | 10       | 21:14         |


## Результаты замеров в режиме агента с облачными моделями

| сетап                         | агент            | модель          | cost  | время  1 | оценка1 | время review | время 2 | оценка 2 | время 3 | оценка 3 | время 1+r+2+3 |
|-------------------------------|------------------|-----------------|-------|----------|---------|--------------|---------|----------|---------|----------|---------------|
| qwen3.6_remote-qwen_code_cli  | qwen_code_cli    | Qwen3.6 Plus?   | 0     | 3:05     | 5       | 4:32         | 2:45    | 4.5      | 3:03    | 8.5      | 13:25         |
| qwen3.6_remote-qwen_code      | qwen_code_plugin | Qwen3.6 Plus?   | 0     | 1:56     | 4.5     | 4:31         | 0:32    | 5        | 3:39    | 7        | 10:38         |
| qwen3.5_remote-kilo_code      | kilo_code        | Qwen3.5 Plus    | $0,31 | 2:03     | 4       | 0:22         | 0:39    | 4        | 3:49    | 9        | 6:53          |
| opus4.6-kilo_code             | kilo_code        | Claude Opus 4.6 | $3.35 | 2:22     | 5.5     | 0:50         | 3:47    | 8        | 5:16    | 10       | 12:15         |


## Таблица оценки качества кода

| Критерий                                                                                       | Макс. балл |
|------------------------------------------------------------------------------------------------|------------|
| **Точность денежных расчётов** (BigDecimal + округление + корректное преобразование)           | 3.0        |
| **Типобезопасность** (enum для категорий, DTO вместо Map)                                      | 2.0        |
| **Настраиваемость порога** (не магическое число)                                               | 1.0        |
| **Валидация и обработка ошибок** (null, неотрицательность, диапазон скидки, пропуск элементов) | 1.5        |
| **Логирование** (не System.out/err)                                                            | 0.5        |
| **Модульные тесты** (наличие)                                                                  | 1.0        |
| **Иммутабельность DTO**                                                                        | 0.5        |
| **Чистая архитектура** (разделение ответственности, внедрение зависимостей)                    | 0.5        |
| **Итого**                                                                                      | **10.0**   |


## Config for claude code

export ANTHROPIC_BASE_URL=http://localhost:1234
export ANTHROPIC_AUTH_TOKEN=lmstudio
export CLAUDE_CODE_MAX_TOOL_USE_CONCURRENCY="2"
export CLAUDE_CODE_NO_FLICKER="0"
export ANTHROPIC_MODEL="unsloth/gemma-4-26b-a4b-it@q4_k_m"
export CLAUDE_CODE_AUTO_COMPACT_WINDOW="12000"
export CLAUDE_AUTOCOMPACT_PCT_OVERRIDE="90"
export ANTHROPIC_DEFAULT_OPUS_MODEL="unsloth/gemma-4-26b-a4b-it@q4_k_m"
export ANTHROPIC_DEFAULT_SONNET_MODEL="unsloth/gemma-4-26b-a4b-it@q4_k_m"
export ANTHROPIC_DEFAULT_HAIKU_MODEL="unsloth/gemma-4-26b-a4b-it@q4_k_m"
export CLAUDE_CODE_SUBAGENT_MODEL="unsloth/gemma-4-26b-a4b-it@q4_k_m"
export API_TIMEOUT_MS="30000000"
export BASH_DEFAULT_TIMEOUT_MS="2400000"
export BASH_MAX_TIMEOUT_MS="2500000"
export CLAUDE_CODE_MAX_OUTPUT_TOKENS="3000"
export CLAUDE_CODE_FILE_READ_MAX_OUTPUT_TOKENS="3000"
export CLAUDE_CODE_ATTRIBUTION_HEADER="0"
export CLAUDE_CODE_DISABLE_1M_CONTEXT="1"
export CLAUDE_CODE_DISABLE_ADAPTIVE_THINKING="1"
















