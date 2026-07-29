from typing import List

from src.app.schemas.game import Game


class GameProvider:
    def __init__(self) -> None:
        self._games: List[Game] = []

    def add_game(self, game: Game) -> None:
        self._games.append(game)

    def list_games(self) -> List[Game]:
        return self._games

    def get_game_by_id(self, game_id: int) -> Game:
        for game in self._games:
            if game.id == game_id:
                return game
        raise KeyError("game_not_found")
