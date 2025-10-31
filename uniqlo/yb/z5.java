package yb;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class z5 extends gb.a {
    public static final Parcelable.Creator<z5> CREATOR = new c6();

    /* renamed from: a, reason: collision with root package name */
    public final int f37477a;

    /* renamed from: b, reason: collision with root package name */
    public final String f37478b;

    /* renamed from: c, reason: collision with root package name */
    public final long f37479c;

    /* renamed from: d, reason: collision with root package name */
    public final Long f37480d;

    /* renamed from: e, reason: collision with root package name */
    public final String f37481e;

    /* renamed from: f, reason: collision with root package name */
    public final String f37482f;

    /* renamed from: i, reason: collision with root package name */
    public final Double f37483i;

    public z5(b6 b6Var) {
        this(b6Var.f36854c, b6Var.f36853b, b6Var.f36855d, b6Var.f36856e);
    }

    public final Object X() {
        Long l10 = this.f37480d;
        if (l10 != null) {
            return l10;
        }
        Double d5 = this.f37483i;
        if (d5 != null) {
            return d5;
        }
        String str = this.f37481e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f37477a);
        gb.b.m(parcel, 2, this.f37478b, false);
        gb.b.j(parcel, 3, this.f37479c);
        gb.b.k(parcel, 4, this.f37480d);
        gb.b.m(parcel, 6, this.f37481e, false);
        gb.b.m(parcel, 7, this.f37482f, false);
        gb.b.e(parcel, 8, this.f37483i);
        gb.b.s(r10, parcel);
    }

    public z5(String str, String str2, long j10, Object obj) {
        com.google.android.gms.common.internal.r.f(str);
        this.f37477a = 2;
        this.f37478b = str;
        this.f37479c = j10;
        this.f37482f = str2;
        if (obj == null) {
            this.f37480d = null;
            this.f37483i = null;
            this.f37481e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f37480d = (Long) obj;
            this.f37483i = null;
            this.f37481e = null;
        } else if (obj instanceof String) {
            this.f37480d = null;
            this.f37483i = null;
            this.f37481e = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f37480d = null;
                this.f37483i = (Double) obj;
                this.f37481e = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }

    public z5(int i10, String str, long j10, Long l10, Float f10, String str2, String str3, Double d5) {
        this.f37477a = i10;
        this.f37478b = str;
        this.f37479c = j10;
        this.f37480d = l10;
        if (i10 == 1) {
            this.f37483i = f10 != null ? Double.valueOf(f10.doubleValue()) : null;
        } else {
            this.f37483i = d5;
        }
        this.f37481e = str2;
        this.f37482f = str3;
    }
}
