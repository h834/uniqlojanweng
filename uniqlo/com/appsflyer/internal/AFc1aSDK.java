package com.appsflyer.internal;

import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import com.appsflyer.internal.AFj1xSDK;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AFc1aSDK {
    public static Uri AFKeystoreWrapper(Intent intent) {
        if (intent == null) {
            return null;
        }
        AFj1xSDK aFj1xSDK = new AFj1xSDK(intent);
        Intrinsics.checkNotNullParameter("android.intent.extra.REFERRER", "");
        Uri uri = (Uri) ((Parcelable) aFj1xSDK.AFInAppEventType(new AFj1xSDK.AnonymousClass4("android.intent.extra.REFERRER"), "Error while trying to read android.intent.extra.REFERRER extra from intent", null, true));
        if (uri != null) {
            return uri;
        }
        String valueOf = aFj1xSDK.valueOf("android.intent.extra.REFERRER_NAME");
        if (valueOf == null) {
            return null;
        }
        return Uri.parse(valueOf);
    }
}
