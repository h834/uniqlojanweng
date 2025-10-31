package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f8566a;

    public h(@NonNull Activity activity) {
        if (activity != null) {
            this.f8566a = activity;
            return;
        }
        throw new NullPointerException("Activity must not be null");
    }
}
