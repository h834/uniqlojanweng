package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* compiled from: Month.java */
/* loaded from: classes2.dex */
public final class v implements Comparable<v>, Parcelable {
    public static final Parcelable.Creator<v> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final Calendar f9282a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9283b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9284c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9285d;

    /* renamed from: e, reason: collision with root package name */
    public final int f9286e;

    /* renamed from: f, reason: collision with root package name */
    public final long f9287f;

    /* renamed from: i, reason: collision with root package name */
    public String f9288i;

    /* compiled from: Month.java */
    /* loaded from: classes2.dex */
    public class a implements Parcelable.Creator<v> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        public final v createFromParcel(@NonNull Parcel parcel) {
            return v.d(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        public final v[] newArray(int i10) {
            return new v[i10];
        }
    }

    public v(@NonNull Calendar calendar) {
        calendar.set(5, 1);
        Calendar c10 = e0.c(calendar);
        this.f9282a = c10;
        this.f9283b = c10.get(2);
        this.f9284c = c10.get(1);
        this.f9285d = c10.getMaximum(7);
        this.f9286e = c10.getActualMaximum(5);
        this.f9287f = c10.getTimeInMillis();
    }

    @NonNull
    public static v d(int i10, int i11) {
        Calendar e10 = e0.e(null);
        e10.set(1, i10);
        e10.set(2, i11);
        return new v(e10);
    }

    @NonNull
    public static v e(long j10) {
        Calendar e10 = e0.e(null);
        e10.setTimeInMillis(j10);
        return new v(e10);
    }

    @Override // java.lang.Comparable
    public final int compareTo(@NonNull v vVar) {
        return this.f9282a.compareTo(vVar.f9282a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (this.f9283b == vVar.f9283b && this.f9284c == vVar.f9284c) {
            return true;
        }
        return false;
    }

    @NonNull
    public final String h() {
        if (this.f9288i == null) {
            this.f9288i = e0.b("yMMMM", Locale.getDefault()).format(new Date(this.f9282a.getTimeInMillis()));
        }
        return this.f9288i;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f9283b), Integer.valueOf(this.f9284c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeInt(this.f9284c);
        parcel.writeInt(this.f9283b);
    }
}
