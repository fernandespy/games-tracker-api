from fastapi import APIRouter


from src.app.games.services import games_services
from src.app.games.schemas import games



v1_games_router = APIRouter()


@v1_games_router.get("/check", status_code=201)
def check():
    return {"message": "Game Tracker API is checked and running successfully!"}

db_temp = []

@v1_games_router.post("/games", status_code=200)
def create(games: games.Games):
    # Implementation for creating a game
    db_temp.append(games.model_dump())
    return {"message": f"Game created successfully!: {games}"}

@v1_games_router.get("/games", status_code=200)
def list_games():
    return {"games": db_temp}