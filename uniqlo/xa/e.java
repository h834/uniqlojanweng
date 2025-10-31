package xa;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kb.a;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class e extends zzbz {
    public static final Parcelable.Creator<e> CREATOR = new f();

    /* renamed from: i, reason: collision with root package name */
    public static final w.b f35223i;

    /* renamed from: a, reason: collision with root package name */
    public final int f35224a;

    /* renamed from: b, reason: collision with root package name */
    public List f35225b;

    /* renamed from: c, reason: collision with root package name */
    public List f35226c;

    /* renamed from: d, reason: collision with root package name */
    public List f35227d;

    /* renamed from: e, reason: collision with root package name */
    public List f35228e;

    /* renamed from: f, reason: collision with root package name */
    public List f35229f;

    static {
        w.b bVar = new w.b();
        f35223i = bVar;
        bVar.put("registered", a.C0272a.X(2, "registered"));
        bVar.put("in_progress", a.C0272a.X(3, "in_progress"));
        bVar.put("success", a.C0272a.X(4, "success"));
        bVar.put("failed", a.C0272a.X(5, "failed"));
        bVar.put("escrowed", a.C0272a.X(6, "escrowed"));
    }

    public e() {
        this.f35224a = 1;
    }

    @Override // kb.a
    public final Map getFieldMappings() {
        return f35223i;
    }

    @Override // kb.a
    public final Object getFieldValue(a.C0272a c0272a) {
        switch (c0272a.f20797i) {
            case 1:
                return Integer.valueOf(this.f35224a);
            case 2:
                return this.f35225b;
            case 3:
                return this.f35226c;
            case 4:
                return this.f35227d;
            case 5:
                return this.f35228e;
            case 6:
                return this.f35229f;
            default:
                throw new IllegalStateException("Unknown SafeParcelable id=" + c0272a.f20797i);
        }
    }

    @Override // kb.a
    public final boolean isFieldSet(a.C0272a c0272a) {
        return true;
    }

    @Override // kb.a
    public final void setStringsInternal(a.C0272a c0272a, String str, ArrayList arrayList) {
        int i10 = c0272a.f20797i;
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 != 4) {
                    if (i10 != 5) {
                        if (i10 == 6) {
                            this.f35229f = arrayList;
                            return;
                        }
                        throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string list.", Integer.valueOf(i10)));
                    }
                    this.f35228e = arrayList;
                    return;
                }
                this.f35227d = arrayList;
                return;
            }
            this.f35226c = arrayList;
            return;
        }
        this.f35225b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f35224a);
        gb.b.o(parcel, 2, this.f35225b);
        gb.b.o(parcel, 3, this.f35226c);
        gb.b.o(parcel, 4, this.f35227d);
        gb.b.o(parcel, 5, this.f35228e);
        gb.b.o(parcel, 6, this.f35229f);
        gb.b.s(r10, parcel);
    }

    public e(int i10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5) {
        this.f35224a = i10;
        this.f35225b = arrayList;
        this.f35226c = arrayList2;
        this.f35227d = arrayList3;
        this.f35228e = arrayList4;
        this.f35229f = arrayList5;
    }
}
