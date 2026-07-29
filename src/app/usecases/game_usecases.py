from src.app.providers.game_provider import GameProvider
from src.app.schemas.game import Game


class GameUseCases:
    def __init__(self, provider: GameProvider) -> None:
        self.provider = provider

    def create_game(self, game: Game) -> None:
        self.provider.add_game(game)

    def list_games(self) -> list[Game]:
        return self.provider.list_games()

    def get_game_by_id(self, game_id: int) -> Game:
        return self.provider.get_game_by_id(game_id)
