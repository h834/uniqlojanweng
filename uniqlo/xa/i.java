package xa;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kb.a;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class i extends zzbz {
    public static final Parcelable.Creator<i> CREATOR = new j();

    /* renamed from: p, reason: collision with root package name */
    public static final HashMap f35237p;

    /* renamed from: a, reason: collision with root package name */
    public final Set f35238a;

    /* renamed from: b, reason: collision with root package name */
    public final int f35239b;

    /* renamed from: c, reason: collision with root package name */
    public String f35240c;

    /* renamed from: d, reason: collision with root package name */
    public int f35241d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f35242e;

    /* renamed from: f, reason: collision with root package name */
    public final PendingIntent f35243f;

    /* renamed from: i, reason: collision with root package name */
    public final a f35244i;

    static {
        HashMap hashMap = new HashMap();
        f35237p = hashMap;
        hashMap.put("accountType", new a.C0272a(7, false, 7, false, "accountType", 2, null));
        hashMap.put("status", new a.C0272a(0, false, 0, false, "status", 3, null));
        hashMap.put("transferBytes", new a.C0272a(8, false, 8, false, "transferBytes", 4, null));
    }

    public i() {
        this.f35238a = new w.d(3);
        this.f35239b = 1;
    }

    @Override // kb.a
    public final /* synthetic */ Map getFieldMappings() {
        return f35237p;
    }

    @Override // kb.a
    public final Object getFieldValue(a.C0272a c0272a) {
        int i10 = c0272a.f20797i;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return this.f35242e;
                    }
                    throw new IllegalStateException("Unknown SafeParcelable id=" + c0272a.f20797i);
                }
                return Integer.valueOf(this.f35241d);
            }
            return this.f35240c;
        }
        return Integer.valueOf(this.f35239b);
    }

    @Override // kb.a
    public final boolean isFieldSet(a.C0272a c0272a) {
        return this.f35238a.contains(Integer.valueOf(c0272a.f20797i));
    }

    @Override // kb.a
    public final void setDecodedBytesInternal(a.C0272a c0272a, String str, byte[] bArr) {
        int i10 = c0272a.f20797i;
        if (i10 == 4) {
            this.f35242e = bArr;
            this.f35238a.add(Integer.valueOf(i10));
            return;
        }
        throw new IllegalArgumentException(androidx.activity.b.c("Field with id=", i10, " is not known to be an byte array."));
    }

    @Override // kb.a
    public final void setIntegerInternal(a.C0272a c0272a, String str, int i10) {
        int i11 = c0272a.f20797i;
        if (i11 == 3) {
            this.f35241d = i10;
            this.f35238a.add(Integer.valueOf(i11));
            return;
        }
        throw new IllegalArgumentException(androidx.activity.b.c("Field with id=", i11, " is not known to be an int."));
    }

    @Override // kb.a
    public final void setStringInternal(a.C0272a c0272a, String str, String str2) {
        int i10 = c0272a.f20797i;
        if (i10 == 2) {
            this.f35240c = str2;
            this.f35238a.add(Integer.valueOf(i10));
            return;
        }
        throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string.", Integer.valueOf(i10)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        Set set = this.f35238a;
        if (set.contains(1)) {
            gb.b.g(parcel, 1, this.f35239b);
        }
        if (set.contains(2)) {
            gb.b.m(parcel, 2, this.f35240c, true);
        }
        if (set.contains(3)) {
            gb.b.g(parcel, 3, this.f35241d);
        }
        if (set.contains(4)) {
            gb.b.d(parcel, 4, this.f35242e, true);
        }
        if (set.contains(5)) {
            gb.b.l(parcel, 5, this.f35243f, i10, true);
        }
        if (set.contains(6)) {
            gb.b.l(parcel, 6, this.f35244i, i10, true);
        }
        gb.b.s(r10, parcel);
    }

    public i(HashSet hashSet, int i10, String str, int i11, byte[] bArr, PendingIntent pendingIntent, a aVar) {
        this.f35238a = hashSet;
        this.f35239b = i10;
        this.f35240c = str;
        this.f35241d = i11;
        this.f35242e = bArr;
        this.f35243f = pendingIntent;
        this.f35244i = aVar;
    }
}
