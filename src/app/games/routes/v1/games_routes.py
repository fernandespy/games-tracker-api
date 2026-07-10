from fastapi import APIRouter

v1_games_router = APIRouter()

api_prefix = "/api/v1/games"
@v1_games_router.get(f"{api_prefix}" )
def check():
    return {"message": "Game Tracker API"}
