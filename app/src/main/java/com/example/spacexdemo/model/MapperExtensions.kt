package com.example.spacexdemo.model

import com.example.spacexdemo.data.remote.dto.ResponseDtoItem

fun ResponseDtoItem.toLaunch() = Launch(
    auto_update = auto_update,
    capsules = capsules,
    crew = crew,
    date_local = date_local,
    date_precision = date_precision,
    date_unix = date_unix,
    date_utc = date_utc,
    details = details,
    flight_number = flight_number,
    id = id,
    launch_library_id = launch_library_id,
    launchpad = launchpad,
    name = name,
    net = net,
    payloads = payloads,
    rocket = rocket,
    ships = ships,
    static_fire_date_unix = static_fire_date_unix,
    static_fire_date_utc = static_fire_date_utc,
    success = success,
    tbd = tbd,
    upcoming = upcoming,
    window = window
)