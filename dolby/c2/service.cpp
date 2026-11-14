/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

#define LOG_TAG "vendor.dolby.media.c2@1.0-service"

#include <signal.h>

#include <C2Component.h>
#include <binder/ProcessState.h>
#include <codec2/hidl/1.0/ComponentStore.h>
#include <hidl/HidlTransportSupport.h>
#include <log/log.h>

namespace android {
std::shared_ptr<C2ComponentStore> GetCodec2DolbyComponentStore();
}  // namespace android

using ::android::sp;
using ::android::hardware::configureRpcThreadpool;
using ::android::hardware::joinRpcThreadpool;
using ::android::hardware::media::c2::V1_0::IComponentStore;
using ::android::hardware::media::c2::V1_0::utils::ComponentStore;

int main() {
    ALOGD("vendor.dolby.media.c2@1.0-service starting...");
    signal(SIGPIPE, SIG_IGN);

    android::ProcessState::initWithDriver("/dev/vndbinder");
    android::ProcessState::self()->startThreadPool();

    configureRpcThreadpool(8, true /* callerWillJoin */);

    sp<IComponentStore> store = new ComponentStore(android::GetCodec2DolbyComponentStore());
    if (store == nullptr) {
        ALOGE("Cannot create Codec2's IComponentStore service.");
        return 1;
    }

    if (store->registerAsService("default1") != android::OK) {
        ALOGE("Cannot register Codec2's IComponentStore service.");
        return 1;
    }

    joinRpcThreadpool();
    return 0;
}
