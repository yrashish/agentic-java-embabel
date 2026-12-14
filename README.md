# Agentic Java with Embabel: code examples

Code examples for the book *Mastering Embabel* (Apress) by Ashish Choudhary.

| Chapter | Project | What it shows |
|---|---|---|
| 1 | [`chapter-01/hello-agent`](chapter-01/hello-agent) | A minimal Embabel agent with one action, called over HTTP |

## Requirements

- JDK 21 or later
- Maven 3.9 or later
- An OpenAI API key

Chapter 1 uses Spring Boot 4.1.1 and Embabel 1.5.2.

## Run the Chapter 1 example

```bash
cd chapter-01/hello-agent
export OPENAI_API_KEY=API_KEY
mvn spring-boot:run
```

Replace `API_KEY` with your OpenAI API key. Then, from another terminal:

```bash
curl "http://localhost:8080/greet?name=Ashish"
```
