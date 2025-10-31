package mj;

import an.o1;
import ij.py;
import kotlin.jvm.functions.Function0;
import um.z;

/* compiled from: Function0.java */
/* loaded from: classes2.dex */
public final class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0311a f23224a;

    /* compiled from: Function0.java */
    /* renamed from: mj.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0311a {
    }

    public a(InterfaceC0311a interfaceC0311a) {
        this.f23224a = interfaceC0311a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z10;
        z zVar = ((py) this.f23224a).D;
        if (zVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            zVar.A(false);
            zVar.f32758v.c(o1.f1589a);
            return null;
        }
        return null;
    }
}
