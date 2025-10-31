package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Objects;

/* compiled from: CalendarConstraints.java */
/* loaded from: classes2.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0119a();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final v f9201a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final v f9202b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final c f9203c;

    /* renamed from: d, reason: collision with root package name */
    public final v f9204d;

    /* renamed from: e, reason: collision with root package name */
    public final int f9205e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9206f;

    /* renamed from: i, reason: collision with root package name */
    public final int f9207i;

    /* compiled from: CalendarConstraints.java */
    /* renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0119a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        public final a createFromParcel(@NonNull Parcel parcel) {
            return new a((v) parcel.readParcelable(v.class.getClassLoader()), (v) parcel.readParcelable(v.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (v) parcel.readParcelable(v.class.getClassLoader()), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* compiled from: CalendarConstraints.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: f, reason: collision with root package name */
        public static final long f9208f = e0.a(v.d(1900, 0).f9287f);

        /* renamed from: g, reason: collision with root package name */
        public static final long f9209g = e0.a(v.d(2100, 11).f9287f);

        /* renamed from: a, reason: collision with root package name */
        public final long f9210a;

        /* renamed from: b, reason: collision with root package name */
        public final long f9211b;

        /* renamed from: c, reason: collision with root package name */
        public Long f9212c;

        /* renamed from: d, reason: collision with root package name */
        public final int f9213d;

        /* renamed from: e, reason: collision with root package name */
        public final c f9214e;

        public b(@NonNull a aVar) {
            this.f9210a = f9208f;
            this.f9211b = f9209g;
            this.f9214e = new e(Long.MIN_VALUE);
            this.f9210a = aVar.f9201a.f9287f;
            this.f9211b = aVar.f9202b.f9287f;
            this.f9212c = Long.valueOf(aVar.f9204d.f9287f);
            this.f9213d = aVar.f9205e;
            this.f9214e = aVar.f9203c;
        }
    }

    /* compiled from: CalendarConstraints.java */
    /* loaded from: classes2.dex */
    public interface c extends Parcelable {
        boolean K(long j10);
    }

    public a(v vVar, v vVar2, c cVar, v vVar3, int i10) {
        Objects.requireNonNull(vVar, "start cannot be null");
        Objects.requireNonNull(vVar2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f9201a = vVar;
        this.f9202b = vVar2;
        this.f9204d = vVar3;
        this.f9205e = i10;
        this.f9203c = cVar;
        Calendar calendar = vVar.f9282a;
        if (vVar3 != null && calendar.compareTo(vVar3.f9282a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (vVar3 != null && vVar3.f9282a.compareTo(vVar2.f9282a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 >= 0 && i10 <= e0.e(null).getMaximum(7)) {
            if (calendar instanceof GregorianCalendar) {
                int i11 = vVar2.f9284c;
                int i12 = vVar.f9284c;
                this.f9207i = (vVar2.f9283b - vVar.f9283b) + ((i11 - i12) * 12) + 1;
                this.f9206f = (i11 - i12) + 1;
                return;
            }
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        throw new IllegalArgumentException("firstDayOfWeek is not valid");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f9201a.equals(aVar.f9201a) && this.f9202b.equals(aVar.f9202b) && u0.b.a(this.f9204d, aVar.f9204d) && this.f9205e == aVar.f9205e && this.f9203c.equals(aVar.f9203c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9201a, this.f9202b, this.f9204d, Integer.valueOf(this.f9205e), this.f9203c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f9201a, 0);
        parcel.writeParcelable(this.f9202b, 0);
        parcel.writeParcelable(this.f9204d, 0);
        parcel.writeParcelable(this.f9203c, 0);
        parcel.writeInt(this.f9205e);
    }
}
