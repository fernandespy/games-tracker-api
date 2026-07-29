from fastapi import APIRouter, HTTPException

from src.app.schemas.game import Game, GameCreateResponse, GameDetailResponse, GamesListResponse
from src.app.usecases.game_usecases import GameUseCases
from src.app.providers.game_provider import GameProvider

router = APIRouter(prefix="/api/v1/games-tracker", tags=["games"])
provider = GameProvider()
use_cases = GameUseCases(provider)


@router.post("/games", response_model=GameCreateResponse)
def create_game(game: Game):
    use_cases.create_game(game)
    return {"message": f"Game created successfully!: {game.name}"}


@router.get("/games", response_model=GamesListResponse)
def list_games():
    return {"games": use_cases.list_games()}


@router.get("/games/{game_id}", response_model=GameDetailResponse)
def get_game_by_id(game_id: int):
    try:
        game = use_cases.get_game_by_id(game_id)
    except KeyError as exc:
        raise HTTPException(status_code=404, detail="Game not found") from exc
    return {"game": game}


@router.get("/check", status_code=201)
def check():
    return {"message": "Game Tracker API is checked and running successfully!"}
