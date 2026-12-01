#pragma once

#include <string>

#include "application/motion_manager/motion_event.hpp"
#include "application/storage/storage_config.hpp"

class EventStorage
{
public:
    explicit EventStorage(const StorageConfig& config = {});

    bool save(const MotionEvent& event);

	std::vector<std::filesystem::path> list() const;

private:
    StorageConfig config_;

    void enforce_limit();
};
