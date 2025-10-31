package mj;

import an.a0;
import h1.n;
import ij.l;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import lj.b;
import ol.m;
import ol.s;

/* compiled from: OnPageSelectedListener.java */
/* loaded from: classes2.dex */
public final class g implements b.InterfaceC0295b {

    /* renamed from: a, reason: collision with root package name */
    public final a f23232a;

    /* compiled from: OnPageSelectedListener.java */
    /* loaded from: classes2.dex */
    public interface a {
    }

    public g(a aVar) {
        this.f23232a = aVar;
    }

    @Override // lj.b.InterfaceC0295b
    public final void a(int i10) {
        boolean z10;
        List list;
        m mVar;
        List list2;
        List list3;
        List list4;
        s sVar = ((l) this.f23232a).F;
        boolean z11 = true;
        if (sVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            a0 a0Var = sVar.f26675q;
            if (a0Var.z0()) {
                if (Intrinsics.a(Locale.getDefault().getLanguage(), Locale.CANADA_FRENCH.getLanguage())) {
                    m.Companion.getClass();
                    list4 = m.NativeCAOnboarding;
                    mVar = (m) list4.get(i10);
                } else {
                    m.Companion.getClass();
                    list3 = m.allGlobalOnboardings;
                    mVar = (m) list3.get(i10);
                }
            } else if (a0Var.B0()) {
                m.Companion.getClass();
                list2 = m.allPlstOnboadings;
                mVar = (m) list2.get(i10);
            } else {
                m.Companion.getClass();
                list = m.allOnboardings;
                mVar = (m) list.get(i10);
            }
            n nVar = sVar.f26679v;
            if (mVar != m.LAST && mVar != m.GLOBAL_LAST) {
                z11 = false;
            }
            nVar.s(z11);
        }
    }
}
