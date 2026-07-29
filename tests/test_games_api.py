from fastapi.testclient import TestClient

from src.app.main import app

client = TestClient(app)


def test_health_check_endpoint():
    response = client.get("/api/v1/games-tracker/check")
    assert response.status_code == 201
    assert response.json()["message"].startswith("Game Tracker API")


def test_create_and_list_games():
    payload = {
        "id": 1,
        "name": "Minecraft",
        "genre": "Adventure",
        "platform": "PC",
        "rating": 4.8,
        "status": "playing",
    }

    create_response = client.post("/api/v1/games-tracker/games", json=payload)
    assert create_response.status_code == 200

    list_response = client.get("/api/v1/games-tracker/games")
    assert list_response.status_code == 200
    assert list_response.json()["games"][0]["name"] == "Minecraft"


def test_get_game_by_id():
    response = client.get("/api/v1/games-tracker/games/1")
    assert response.status_code == 200
    assert response.json()["game"]["name"] == "Minecraft"


def test_swagger_docs_are_available():
    response = client.get("/docs")
    assert response.status_code == 200
