package eb;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.SurfaceHolder;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class a0 implements Continuation, od.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12706a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12707b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f12708c;

    public /* synthetic */ a0(int i10, Object obj, Object obj2) {
        this.f12706a = i10;
        this.f12707b = obj;
        this.f12708c = obj2;
    }

    public final a0 a(a0 a0Var) {
        Object obj = this.f12707b;
        if (((ni.a) obj).equals((ni.a) a0Var.f12707b)) {
            if (e()) {
                return a0Var;
            }
            if (a0Var.e()) {
                return this;
            }
            int[] iArr = (int[]) this.f12708c;
            int[] iArr2 = (int[]) a0Var.f12708c;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i10 = length; i10 < iArr.length; i10++) {
                int i11 = iArr2[i10 - length] + iArr[i10];
                ((ni.a) obj).getClass();
                iArr3[i10] = i11 % 929;
            }
            return new a0((ni.a) obj, iArr3);
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public final int b(int i10) {
        if (i10 == 0) {
            return c(0);
        }
        Object obj = this.f12707b;
        Object obj2 = this.f12708c;
        if (i10 == 1) {
            int i11 = 0;
            for (int i12 : (int[]) obj2) {
                ((ni.a) obj).getClass();
                i11 = (i11 + i12) % 929;
            }
            return i11;
        }
        int i13 = ((int[]) obj2)[0];
        int length = ((int[]) obj2).length;
        for (int i14 = 1; i14 < length; i14++) {
            int b9 = ((ni.a) obj).b(i10, i13) + ((int[]) obj2)[i14];
            ((ni.a) obj).getClass();
            i13 = b9 % 929;
        }
        return i13;
    }

    public final int c(int i10) {
        return ((int[]) this.f12708c)[(((int[]) r0).length - 1) - i10];
    }

    public final int d() {
        return ((int[]) this.f12708c).length - 1;
    }

    public final boolean e() {
        if (((int[]) this.f12708c)[0] != 0) {
            return false;
        }
        return true;
    }

    public final a0 f(int i10) {
        Object obj = this.f12707b;
        if (i10 == 0) {
            return ((ni.a) obj).f24438c;
        }
        if (i10 == 1) {
            return this;
        }
        Object obj2 = this.f12708c;
        int length = ((int[]) obj2).length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = ((ni.a) obj).b(((int[]) obj2)[i11], i10);
        }
        return new a0((ni.a) obj, iArr);
    }

    public final a0 g(a0 a0Var) {
        ni.a aVar = (ni.a) this.f12707b;
        if (aVar.equals((ni.a) a0Var.f12707b)) {
            if (!e() && !a0Var.e()) {
                int[] iArr = (int[]) this.f12708c;
                int length = iArr.length;
                int[] iArr2 = (int[]) a0Var.f12708c;
                int length2 = iArr2.length;
                int[] iArr3 = new int[(length + length2) - 1];
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = iArr[i10];
                    for (int i12 = 0; i12 < length2; i12++) {
                        int i13 = i10 + i12;
                        int b9 = aVar.b(i11, iArr2[i12]) + iArr3[i13];
                        aVar.getClass();
                        iArr3[i13] = b9 % 929;
                    }
                }
                return new a0(aVar, iArr3);
            }
            return aVar.f24438c;
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public final a0 h() {
        Object obj = this.f12708c;
        int length = ((int[]) obj).length;
        int[] iArr = new int[length];
        int i10 = 0;
        while (true) {
            Object obj2 = this.f12707b;
            if (i10 < length) {
                int i11 = ((int[]) obj)[i10];
                ((ni.a) obj2).getClass();
                iArr[i10] = (929 - i11) % 929;
                i10++;
            } else {
                return new a0((ni.a) obj2, iArr);
            }
        }
    }

    public final a0 i(a0 a0Var) {
        if (((ni.a) this.f12707b).equals((ni.a) a0Var.f12707b)) {
            if (a0Var.e()) {
                return this;
            }
            return a(a0Var.h());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z10;
        b bVar = (b) this.f12707b;
        Bundle bundle = (Bundle) this.f12708c;
        bVar.getClass();
        if (task.isSuccessful()) {
            Bundle bundle2 = (Bundle) task.getResult();
            if (bundle2 != null && bundle2.containsKey("google.messenger")) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return bVar.a(bundle).onSuccessTask(z.f12766a, aj.t.f1123q);
            }
            return task;
        }
        return task;
    }

    public final String toString() {
        switch (this.f12706a) {
            case 2:
                StringBuilder sb2 = new StringBuilder(d() * 8);
                for (int d5 = d(); d5 >= 0; d5--) {
                    int c10 = c(d5);
                    if (c10 != 0) {
                        if (c10 < 0) {
                            sb2.append(" - ");
                            c10 = -c10;
                        } else if (sb2.length() > 0) {
                            sb2.append(" + ");
                        }
                        if (d5 == 0 || c10 != 1) {
                            sb2.append(c10);
                        }
                        if (d5 != 0) {
                            if (d5 == 1) {
                                sb2.append('x');
                            } else {
                                sb2.append("x^");
                                sb2.append(d5);
                            }
                        }
                    }
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    @Override // od.c
    public final Object zza() {
        Context context = ((nd.h) ((od.c) this.f12707b)).f24387a.f11746a;
        if (context != null) {
            return new nd.m(context, (nd.n) ((od.c) this.f12708c).zza());
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public a0(SurfaceHolder surfaceHolder) {
        this.f12706a = 3;
        if (surfaceHolder != null) {
            this.f12707b = surfaceHolder;
            return;
        }
        throw new IllegalArgumentException("surfaceHolder may not be null");
    }

    public a0(SurfaceTexture surfaceTexture) {
        this.f12706a = 3;
        if (surfaceTexture != null) {
            this.f12708c = surfaceTexture;
            return;
        }
        throw new IllegalArgumentException("surfaceTexture may not be null");
    }

    public a0(ni.a aVar, int[] iArr) {
        this.f12706a = 2;
        if (iArr.length != 0) {
            this.f12707b = aVar;
            int length = iArr.length;
            if (length > 1 && iArr[0] == 0) {
                int i10 = 1;
                while (i10 < length && iArr[i10] == 0) {
                    i10++;
                }
                if (i10 == length) {
                    this.f12708c = new int[]{0};
                    return;
                }
                int i11 = length - i10;
                int[] iArr2 = new int[i11];
                this.f12708c = iArr2;
                System.arraycopy(iArr, i10, iArr2, 0, i11);
                return;
            }
            this.f12708c = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }
}
