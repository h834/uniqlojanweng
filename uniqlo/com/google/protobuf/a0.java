package com.google.protobuf;

/* compiled from: LazyFieldLite.java */
/* loaded from: classes2.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    public volatile n0 f10329a;

    /* renamed from: b, reason: collision with root package name */
    public volatile g f10330b;

    static {
        m.a();
    }

    public final n0 a(n0 n0Var) {
        if (this.f10329a == null) {
            synchronized (this) {
                if (this.f10329a == null) {
                    try {
                        this.f10329a = n0Var;
                        this.f10330b = g.f10379b;
                    } catch (InvalidProtocolBufferException unused) {
                        this.f10329a = n0Var;
                        this.f10330b = g.f10379b;
                    }
                }
            }
        }
        return this.f10329a;
    }

    public final g b() {
        if (this.f10330b != null) {
            return this.f10330b;
        }
        synchronized (this) {
            if (this.f10330b != null) {
                return this.f10330b;
            }
            if (this.f10329a == null) {
                this.f10330b = g.f10379b;
            } else {
                this.f10330b = this.f10329a.e();
            }
            return this.f10330b;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        n0 n0Var = this.f10329a;
        n0 n0Var2 = a0Var.f10329a;
        if (n0Var == null && n0Var2 == null) {
            return b().equals(a0Var.b());
        }
        if (n0Var != null && n0Var2 != null) {
            return n0Var.equals(n0Var2);
        }
        if (n0Var != null) {
            return n0Var.equals(a0Var.a(n0Var.d()));
        }
        return a(n0Var2.d()).equals(n0Var2);
    }

    public int hashCode() {
        return 1;
    }
}
