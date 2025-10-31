package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public interface i {
    void c(@NonNull String str, @NonNull LifecycleCallback lifecycleCallback);

    LifecycleCallback d(@NonNull Class cls, @NonNull String str);

    Activity h();

    void startActivityForResult(@NonNull Intent intent, int i10);
}
