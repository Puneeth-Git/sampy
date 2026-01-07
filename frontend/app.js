var app = angular.module("hotelApp", []);

app.controller("HotelController", function ($scope, $http) {

    var BASE_URL = "http://localhost:49159";

    // 1️⃣ Hotel Timings
    $scope.getTimings = function () {
        $http.get(BASE_URL + "/api/hotels/1/timings")
            .then(function (response) {
                $scope.timings = response.data;
            });
    };

    // 2️⃣ Hotel Reviews
    $scope.getReviews = function () {
        $http.get(BASE_URL + "/api/hotels/1/reviews")
            .then(function (response) {
                $scope.reviews = response.data;
            });
    };

    // 3️⃣ Save Card
    $scope.saveCard = function () {
        $http.post(BASE_URL + "/api/cards/save", $scope.card)
            .then(function (response) {
                $scope.message =
                    "Card saved. Last 4 digits: " +
                    response.data.lastFourDigits;
            });
    };
});

