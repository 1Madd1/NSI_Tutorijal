products = [
    {
        "name": "Telefon A",
        "store": "Prodavnica 1",
        "price": 50000,
        "rating": 4.8,
        "reviews": 250
    },
    {
        "name": "Telefon A",
        "store": "Prodavnica 2",
        "price": 47000,
        "rating": 4.6,
        "reviews": 180
    },
    {
        "name": "Telefon A",
        "store": "Prodavnica 3",
        "price": 52000,
        "rating": 4.9,
        "reviews": 400
    }
]

def calculate_score(product):
    price_score = 1 / product["price"]
    rating_score = product["rating"] / 5
    review_score = min(product["reviews"] / 500, 1)

    return (
        price_score * 100000 * 0.4 +
        rating_score * 0.4 +
        review_score * 0.2
    )

best_product = max(products, key=calculate_score)

print("NAJBOLJI PROIZVOD:")
print("Naziv:", best_product["name"])
print("Prodavnica:", best_product["store"])
print("Cena:", best_product["price"], "RSD")
print("Ocena:", best_product["rating"])
print("Broj recenzija:", best_product["reviews"])
print("Rezultat:", round(calculate_score(best_product), 3))
