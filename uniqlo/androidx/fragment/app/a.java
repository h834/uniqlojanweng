package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.h0;
import androidx.fragment.app.s0;
import androidx.lifecycle.k;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* compiled from: BackStackRecord.java */
/* loaded from: classes.dex */
public final class a extends s0 implements h0.k, h0.p {

    /* renamed from: q, reason: collision with root package name */
    public final h0 f3335q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f3336r;

    /* renamed from: s, reason: collision with root package name */
    public int f3337s;

    public a(@NonNull h0 h0Var) {
        h0Var.D();
        a0<?> a0Var = h0Var.u;
        if (a0Var != null) {
            a0Var.f3339b.getClassLoader();
        }
        this.f3337s = -1;
        this.f3335q = h0Var;
    }

    @Override // androidx.fragment.app.h0.p
    public final boolean a(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (h0.H(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.f3561g) {
            h0 h0Var = this.f3335q;
            if (h0Var.f3421d == null) {
                h0Var.f3421d = new ArrayList<>();
            }
            h0Var.f3421d.add(this);
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.s0
    public final void d(int i10, Fragment fragment, String str, int i11) {
        String str2 = fragment.U;
        if (str2 != null) {
            s1.c.d(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str3 = fragment.G;
                if (str3 != null && !str.equals(str3)) {
                    throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.G + " now " + str);
                }
                fragment.G = str;
            }
            if (i10 != 0) {
                if (i10 != -1) {
                    int i12 = fragment.E;
                    if (i12 != 0 && i12 != i10) {
                        throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.E + " now " + i10);
                    }
                    fragment.E = i10;
                    fragment.F = i10;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
                }
            }
            b(new s0.a(i11, fragment));
            fragment.A = this.f3335q;
            return;
        }
        throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
    }

    public final void f(int i10) {
        if (!this.f3561g) {
            return;
        }
        if (h0.H(2)) {
            Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
        }
        ArrayList<s0.a> arrayList = this.f3555a;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            s0.a aVar = arrayList.get(i11);
            Fragment fragment = aVar.f3571b;
            if (fragment != null) {
                fragment.f3312z += i10;
                if (h0.H(2)) {
                    Log.v("FragmentManager", "Bump nesting of " + aVar.f3571b + " to " + aVar.f3571b.f3312z);
                }
            }
        }
    }

    public final int g() {
        return i(false);
    }

    @Override // androidx.fragment.app.h0.k
    public final int getId() {
        return this.f3337s;
    }

    public final int h() {
        return i(true);
    }

    public final int i(boolean z10) {
        if (!this.f3336r) {
            if (h0.H(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new b1());
                l("  ", printWriter, true);
                printWriter.close();
            }
            this.f3336r = true;
            boolean z11 = this.f3561g;
            h0 h0Var = this.f3335q;
            if (z11) {
                this.f3337s = h0Var.f3425i.getAndIncrement();
            } else {
                this.f3337s = -1;
            }
            h0Var.s(this, z10);
            return this.f3337s;
        }
        throw new IllegalStateException("commit already called");
    }

    public final void j() {
        if (!this.f3561g) {
            this.h = false;
            this.f3335q.v(this, false);
            return;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    @NonNull
    public final a k(@NonNull Fragment fragment) {
        h0 h0Var = fragment.A;
        if (h0Var != null && h0Var != this.f3335q) {
            throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
        }
        b(new s0.a(6, fragment));
        return this;
    }

    public final void l(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f3562i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f3337s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f3336r);
            if (this.f3560f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f3560f));
            }
            if (this.f3556b != 0 || this.f3557c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3556b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3557c));
            }
            if (this.f3558d != 0 || this.f3559e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3558d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3559e));
            }
            if (this.f3563j != 0 || this.f3564k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3563j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f3564k);
            }
            if (this.f3565l != 0 || this.f3566m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3565l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f3566m);
            }
        }
        ArrayList<s0.a> arrayList = this.f3555a;
        if (!arrayList.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                s0.a aVar = arrayList.get(i10);
                switch (aVar.f3570a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + aVar.f3570a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(aVar.f3571b);
                if (z10) {
                    if (aVar.f3573d != 0 || aVar.f3574e != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f3573d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f3574e));
                    }
                    if (aVar.f3575f != 0 || aVar.f3576g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f3575f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f3576g));
                    }
                }
            }
        }
    }

    @NonNull
    public final a m(@NonNull Fragment fragment) {
        h0 h0Var = fragment.A;
        if (h0Var != null && h0Var != this.f3335q) {
            throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
        }
        b(new s0.a(4, fragment));
        return this;
    }

    @NonNull
    public final a n(@NonNull Fragment fragment) {
        h0 h0Var = fragment.A;
        if (h0Var != null && h0Var != this.f3335q) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
        }
        b(new s0.a(3, fragment));
        return this;
    }

    @NonNull
    public final a o(@NonNull Fragment fragment, @NonNull k.b bVar) {
        h0 h0Var = fragment.A;
        h0 h0Var2 = this.f3335q;
        if (h0Var == h0Var2) {
            if (bVar == k.b.INITIALIZED && fragment.f3292a > -1) {
                throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + " after the Fragment has been created");
            }
            if (bVar != k.b.DESTROYED) {
                b(new s0.a(fragment, bVar));
                return this;
            }
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
        throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + h0Var2);
    }

    @NonNull
    public final a p(@NonNull Fragment fragment) {
        h0 h0Var = fragment.A;
        if (h0Var != null && h0Var != this.f3335q) {
            throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
        }
        b(new s0.a(5, fragment));
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f3337s >= 0) {
            sb2.append(" #");
            sb2.append(this.f3337s);
        }
        if (this.f3562i != null) {
            sb2.append(" ");
            sb2.append(this.f3562i);
        }
        sb2.append("}");
        return sb2.toString();
    }
}
