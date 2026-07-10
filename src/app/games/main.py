from fastapi import FastAPI

from src.app.games.routes.v1.games_routes import v1_games_router


app = FastAPI(
    title="GameTracker API",
    version="1.0.0",
    docs_url="/docs"
)

app.include_router(v1_games_router, prefix="/api/v1/games-tracker")

@app.get("/")
def read_root():
    return {"message": "API rodando com sucesso!"}