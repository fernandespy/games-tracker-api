
from pydantic import BaseModel
class Games(BaseModel):
    id: int
    name: str
    genre: str
    platform: str
    rating: float
    status: str