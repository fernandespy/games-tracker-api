from fastapi import FastAPI

from src.app.routes.games import router as games_router

app = FastAPI(title="Games Tracker API", version="1.0.0")
app.include_router(games_router)
