package h2;

import android.app.AlertDialog;
import android.util.Log;
import com.google.android.gms.common.api.internal.o1;
import java.io.File;
import java.io.IOException;

/* compiled from: FormatHolder.java */
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15335a;

    /* renamed from: b, reason: collision with root package name */
    public Object f15336b;

    /* renamed from: c, reason: collision with root package name */
    public Object f15337c;

    public final void a() {
        this.f15336b = null;
        this.f15337c = null;
    }

    public final void b() {
        try {
            df.d dVar = (df.d) this.f15337c;
            String str = (String) this.f15336b;
            dVar.getClass();
            new File(dVar.f11951c, str).createNewFile();
        } catch (IOException e10) {
            Log.e("FirebaseCrashlytics", "Error creating marker: " + ((String) this.f15336b), e10);
        }
    }

    public final boolean equals(Object obj) {
        boolean z10;
        boolean z11;
        switch (this.f15335a) {
            case 1:
                if (!(obj instanceof u0.c)) {
                    return false;
                }
                u0.c cVar = (u0.c) obj;
                Object obj2 = cVar.f31955a;
                Object obj3 = this.f15336b;
                if (obj2 != obj3 && (obj2 == null || !obj2.equals(obj3))) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    return false;
                }
                Object obj4 = this.f15337c;
                Object obj5 = cVar.f31956b;
                if (obj5 != obj4 && (obj5 == null || !obj5.equals(obj4))) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z11) {
                    return false;
                }
                return true;
            default:
                return super.equals(obj);
        }
    }

    public final int hashCode() {
        int hashCode;
        switch (this.f15335a) {
            case 1:
                Object obj = this.f15336b;
                int i10 = 0;
                if (obj == null) {
                    hashCode = 0;
                } else {
                    hashCode = obj.hashCode();
                }
                Object obj2 = this.f15337c;
                if (obj2 != null) {
                    i10 = obj2.hashCode();
                }
                return hashCode ^ i10;
            default:
                return super.hashCode();
        }
    }

    public final String toString() {
        switch (this.f15335a) {
            case 1:
                return "Pair{" + String.valueOf(this.f15336b) + " " + String.valueOf(this.f15337c) + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ j0(int i10, Object obj, Object obj2) {
        this.f15335a = i10;
        this.f15336b = obj;
        this.f15337c = obj2;
    }

    public j0(o1 o1Var, AlertDialog alertDialog) {
        this.f15335a = 2;
        this.f15337c = o1Var;
        this.f15336b = alertDialog;
    }
}
