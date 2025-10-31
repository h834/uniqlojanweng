package vb;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.location.zzbo;
import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class d extends gb.a {

    @NonNull
    public static final Parcelable.Creator<d> CREATOR = new e1();

    /* renamed from: a, reason: collision with root package name */
    public final long f33272a;

    /* renamed from: b, reason: collision with root package name */
    public final int f33273b;

    /* renamed from: c, reason: collision with root package name */
    public final int f33274c;

    /* renamed from: d, reason: collision with root package name */
    public final long f33275d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f33276e;

    /* renamed from: f, reason: collision with root package name */
    public final WorkSource f33277f;

    public d(long j10, int i10, int i11, long j11, boolean z10, WorkSource workSource) {
        this.f33272a = j10;
        this.f33273b = i10;
        this.f33274c = i11;
        this.f33275d = j11;
        this.f33276e = z10;
        this.f33277f = workSource;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f33272a != dVar.f33272a || this.f33273b != dVar.f33273b || this.f33274c != dVar.f33274c || this.f33275d != dVar.f33275d || this.f33276e != dVar.f33276e || !com.google.android.gms.common.internal.p.a(this.f33277f, dVar.f33277f)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f33272a), Integer.valueOf(this.f33273b), Integer.valueOf(this.f33274c), Long.valueOf(this.f33275d)});
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        int intValue;
        String str2;
        StringBuilder o10 = a0.a.o("CurrentLocationRequest[");
        int i10 = this.f33274c;
        if (i10 != 100) {
            if (i10 != 102) {
                if (i10 != 104) {
                    if (i10 == 105) {
                        str = "PASSIVE";
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    str = "LOW_POWER";
                }
            } else {
                str = "BALANCED_POWER_ACCURACY";
            }
        } else {
            str = "HIGH_ACCURACY";
        }
        o10.append(str);
        long j10 = this.f33272a;
        if (j10 != Long.MAX_VALUE) {
            o10.append(", maxAge=");
            zzbo.zza(j10, o10);
        }
        long j11 = this.f33275d;
        if (j11 != Long.MAX_VALUE) {
            o10.append(", duration=");
            o10.append(j11);
            o10.append("ms");
        }
        boolean z10 = true;
        int i11 = this.f33273b;
        if (i11 != 0) {
            o10.append(", ");
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        str2 = "GRANULARITY_FINE";
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    str2 = "GRANULARITY_COARSE";
                }
            } else {
                str2 = "GRANULARITY_PERMISSION_LEVEL";
            }
            o10.append(str2);
        }
        if (this.f33276e) {
            o10.append(", bypass");
        }
        Method method = mb.l.f23158d;
        WorkSource workSource = this.f33277f;
        if (method != null) {
            try {
                Object invoke = method.invoke(workSource, new Object[0]);
                com.google.android.gms.common.internal.r.j(invoke);
                z10 = ((Boolean) invoke).booleanValue();
            } catch (Exception e10) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e10);
            }
            if (!z10) {
                o10.append(", workSource=");
                o10.append(workSource);
            }
            o10.append(']');
            return o10.toString();
        }
        Method method2 = mb.l.f23157c;
        if (method2 != null) {
            try {
                Object invoke2 = method2.invoke(workSource, new Object[0]);
                com.google.android.gms.common.internal.r.j(invoke2);
                intValue = ((Integer) invoke2).intValue();
            } catch (Exception e11) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e11);
            }
            if (intValue != 0) {
                z10 = false;
            }
            if (!z10) {
            }
            o10.append(']');
            return o10.toString();
        }
        intValue = 0;
        if (intValue != 0) {
        }
        if (!z10) {
        }
        o10.append(']');
        return o10.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.j(parcel, 1, this.f33272a);
        gb.b.g(parcel, 2, this.f33273b);
        gb.b.g(parcel, 3, this.f33274c);
        gb.b.j(parcel, 4, this.f33275d);
        gb.b.a(parcel, 5, this.f33276e);
        gb.b.l(parcel, 6, this.f33277f, i10, false);
        gb.b.s(r10, parcel);
    }
}
