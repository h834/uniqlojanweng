package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Map;

/* compiled from: RemoteMessage.java */
/* loaded from: classes2.dex */
public final class x extends gb.a {
    public static final Parcelable.Creator<x> CREATOR = new y();

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f10066a;

    /* renamed from: b, reason: collision with root package name */
    public w.b f10067b;

    public x(Bundle bundle) {
        this.f10066a = bundle;
    }

    @NonNull
    public final Map<String, String> X() {
        if (this.f10067b == null) {
            w.b bVar = new w.b();
            Bundle bundle = this.f10066a;
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        bVar.put(str, str2);
                    }
                }
            }
            this.f10067b = bVar;
        }
        return this.f10067b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.c(parcel, 2, this.f10066a, false);
        gb.b.s(r10, parcel);
    }
}
