package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f8793a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8794b;

    public u(@NonNull Context context) {
        r.j(context);
        Resources resources = context.getResources();
        this.f8793a = resources;
        this.f8794b = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public final String a(@NonNull String str) {
        String str2 = this.f8794b;
        Resources resources = this.f8793a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
