from pydantic import BaseModel


class Game(BaseModel):
    id: int
    name: str
    genre: str
    platform: str
    rating: float
    status: str


class GameCreateResponse(BaseModel):
    message: str


class GamesListResponse(BaseModel):
    games: list[Game]


class GameDetailResponse(BaseModel):
    game: Game
