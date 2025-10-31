package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class Status extends gb.a implements g, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR;

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public static final Status f8485e;

    /* renamed from: f, reason: collision with root package name */
    @NonNull
    public static final Status f8486f;

    /* renamed from: i, reason: collision with root package name */
    @NonNull
    public static final Status f8487i;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public static final Status f8488p;

    /* renamed from: q, reason: collision with root package name */
    @NonNull
    public static final Status f8489q;

    /* renamed from: a, reason: collision with root package name */
    public final int f8490a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8491b;

    /* renamed from: c, reason: collision with root package name */
    public final PendingIntent f8492c;

    /* renamed from: d, reason: collision with root package name */
    public final fb.b f8493d;

    static {
        new Status(-1, null, null, null);
        f8485e = new Status(0, null, null, null);
        f8486f = new Status(14, null, null, null);
        f8487i = new Status(8, null, null, null);
        f8488p = new Status(15, null, null, null);
        f8489q = new Status(16, null, null, null);
        new Status(17, null, null, null);
        new Status(18, null, null, null);
        CREATOR = new n();
    }

    public Status() {
        throw null;
    }

    public Status(int i10, String str, PendingIntent pendingIntent, fb.b bVar) {
        this.f8490a = i10;
        this.f8491b = str;
        this.f8492c = pendingIntent;
        this.f8493d = bVar;
    }

    public final boolean X() {
        if (this.f8490a <= 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        if (this.f8490a != status.f8490a || !p.a(this.f8491b, status.f8491b) || !p.a(this.f8492c, status.f8492c) || !p.a(this.f8493d, status.f8493d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8490a), this.f8491b, this.f8492c, this.f8493d});
    }

    @NonNull
    public final String toString() {
        p.a aVar = new p.a(this);
        String str = this.f8491b;
        if (str == null) {
            str = b.a(this.f8490a);
        }
        aVar.a(str, "statusCode");
        aVar.a(this.f8492c, "resolution");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f8490a);
        gb.b.m(parcel, 2, this.f8491b, false);
        gb.b.l(parcel, 3, this.f8492c, i10, false);
        gb.b.l(parcel, 4, this.f8493d, i10, false);
        gb.b.s(r10, parcel);
    }

    @Override // com.google.android.gms.common.api.g
    @NonNull
    public final Status getStatus() {
        return this;
    }
}
