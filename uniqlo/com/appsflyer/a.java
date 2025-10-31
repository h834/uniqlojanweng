package com.appsflyer;

import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7688a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f7689b;

    public /* synthetic */ a(int i10, Function1 function1) {
        this.f7688a = i10;
        this.f7689b = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f7688a;
        Function1 function1 = this.f7689b;
        switch (i10) {
            case 0:
                AFLogger.c(function1);
                return;
            default:
                AFLogger.c(function1);
                return;
        }
    }
}
