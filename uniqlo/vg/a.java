package vg;

import ac.g;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.firebase.perf.util.f;
import com.google.firebase.perf.util.k;
import java.util.List;
import java.util.concurrent.TimeUnit;
import pg.o;
import pg.r;
import yg.k;
import yg.l;

/* compiled from: PerfSession.java */
/* loaded from: classes2.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0479a();

    /* renamed from: a, reason: collision with root package name */
    public final String f33429a;

    /* renamed from: b, reason: collision with root package name */
    public final k f33430b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f33431c;

    /* compiled from: PerfSession.java */
    /* renamed from: vg.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0479a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(@NonNull Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(String str, g gVar) {
        this.f33431c = false;
        this.f33429a = str;
        this.f33430b = new k();
    }

    public static yg.k[] b(@NonNull List<a> list) {
        if (list.isEmpty()) {
            return null;
        }
        yg.k[] kVarArr = new yg.k[list.size()];
        yg.k a10 = list.get(0).a();
        boolean z10 = false;
        for (int i10 = 1; i10 < list.size(); i10++) {
            yg.k a11 = list.get(i10).a();
            if (!z10 && list.get(i10).f33431c) {
                kVarArr[0] = a11;
                kVarArr[i10] = a10;
                z10 = true;
            } else {
                kVarArr[i10] = a11;
            }
        }
        if (!z10) {
            kVarArr[0] = a10;
        }
        return kVarArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        if (pg.a.q(r5) != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a c(@NonNull String str) {
        boolean z10;
        r rVar;
        double doubleValue;
        a aVar = new a(str.replace("-", ""), new g());
        pg.a e10 = pg.a.e();
        if (e10.p()) {
            double random = Math.random();
            synchronized (r.class) {
                if (r.f27485b == null) {
                    r.f27485b = new r();
                }
                rVar = r.f27485b;
            }
            f<Double> i10 = e10.i(rVar);
            if (i10.b()) {
                doubleValue = i10.a().doubleValue() / 100.0d;
            }
            f<Double> fVar = e10.f27465a.getDouble("fpr_vc_session_sampling_rate");
            if (fVar.b() && pg.a.q(fVar.a().doubleValue())) {
                e10.f27467c.d("com.google.firebase.perf.SessionSamplingRate", fVar.a().doubleValue());
                doubleValue = fVar.a().doubleValue();
            } else {
                f<Double> b9 = e10.b(rVar);
                if (b9.b() && pg.a.q(b9.a().doubleValue())) {
                    doubleValue = b9.a().doubleValue();
                } else if (e10.f27465a.isLastFetchFailed()) {
                    doubleValue = Double.valueOf(Double.valueOf(0.01d).doubleValue() / 1000.0d).doubleValue();
                } else {
                    doubleValue = Double.valueOf(0.01d).doubleValue();
                }
            }
            if (random < doubleValue) {
                z10 = true;
                aVar.f33431c = z10;
                return aVar;
            }
        }
        z10 = false;
        aVar.f33431c = z10;
        return aVar;
    }

    public final yg.k a() {
        k.c K = yg.k.K();
        K.s();
        yg.k.G((yg.k) K.f10483b, this.f33429a);
        if (this.f33431c) {
            l lVar = l.GAUGES_AND_SYSTEM_EVENTS;
            K.s();
            yg.k.H((yg.k) K.f10483b, lVar);
        }
        return K.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        o oVar;
        long longValue;
        boolean z10;
        boolean z11;
        boolean z12;
        long minutes = TimeUnit.MICROSECONDS.toMinutes(this.f33430b.a());
        pg.a e10 = pg.a.e();
        e10.getClass();
        synchronized (o.class) {
            if (o.f27482b == null) {
                o.f27482b = new o();
            }
            oVar = o.f27482b;
        }
        f<Long> j10 = e10.j(oVar);
        if (j10.b()) {
            if (j10.a().longValue() > 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                longValue = j10.a().longValue();
                if (minutes <= longValue) {
                    return true;
                }
                return false;
            }
        }
        f<Long> l10 = e10.l(oVar);
        if (l10.b()) {
            if (l10.a().longValue() > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                e10.f27467c.c(l10.a().longValue(), "com.google.firebase.perf.SessionsMaxDurationMinutes");
                longValue = l10.a().longValue();
                if (minutes <= longValue) {
                }
            }
        }
        f<Long> c10 = e10.c(oVar);
        if (c10.b()) {
            if (c10.a().longValue() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                longValue = c10.a().longValue();
                if (minutes <= longValue) {
                }
            }
        }
        Long l11 = 240L;
        longValue = l11.longValue();
        if (minutes <= longValue) {
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeString(this.f33429a);
        parcel.writeByte(this.f33431c ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f33430b, 0);
    }

    public a(Parcel parcel) {
        this.f33431c = false;
        this.f33429a = parcel.readString();
        this.f33431c = parcel.readByte() != 0;
        this.f33430b = (com.google.firebase.perf.util.k) parcel.readParcelable(com.google.firebase.perf.util.k.class.getClassLoader());
    }
}
