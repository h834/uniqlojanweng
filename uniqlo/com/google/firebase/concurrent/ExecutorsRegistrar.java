package com.google.firebase.concurrent;

import a2.d;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import fg.b;
import i2.f;
import i2.x;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import me.c;
import re.a;
import re.g;
import re.m;
import re.q;
import se.i;
import se.j;

/* loaded from: classes2.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* renamed from: a, reason: collision with root package name */
    public static final m<ScheduledExecutorService> f9877a = new m<>(new i(0));

    /* renamed from: b, reason: collision with root package name */
    public static final m<ScheduledExecutorService> f9878b = new m<>(new j(0));

    /* renamed from: c, reason: collision with root package name */
    public static final m<ScheduledExecutorService> f9879c = new m<>(new b() { // from class: se.k
        @Override // fg.b
        public final Object get() {
            re.m<ScheduledExecutorService> mVar = ExecutorsRegistrar.f9877a;
            return new g(Executors.newCachedThreadPool(new a("Firebase Blocking", 11, null)), ExecutorsRegistrar.f9880d.get());
        }
    });

    /* renamed from: d, reason: collision with root package name */
    public static final m<ScheduledExecutorService> f9880d = new m<>(new g(1));

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<a<?>> getComponents() {
        a[] aVarArr = new a[4];
        q qVar = new q(me.a.class, ScheduledExecutorService.class);
        int i10 = 0;
        int i11 = 1;
        q[] qVarArr = {new q(me.a.class, ExecutorService.class), new q(me.a.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(qVar);
        for (q qVar2 : qVarArr) {
            if (qVar2 == null) {
                throw new NullPointerException("Null interface");
            }
        }
        Collections.addAll(hashSet, qVarArr);
        aVarArr[0] = new a(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new x(i10), hashSet3);
        q qVar3 = new q(me.b.class, ScheduledExecutorService.class);
        q[] qVarArr2 = {new q(me.b.class, ExecutorService.class), new q(me.b.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(qVar3);
        for (q qVar4 : qVarArr2) {
            if (qVar4 == null) {
                throw new NullPointerException("Null interface");
            }
        }
        Collections.addAll(hashSet4, qVarArr2);
        aVarArr[1] = new a(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new f(i10), hashSet6);
        q qVar5 = new q(c.class, ScheduledExecutorService.class);
        q[] qVarArr3 = {new q(c.class, ExecutorService.class), new q(c.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(qVar5);
        for (q qVar6 : qVarArr3) {
            if (qVar6 == null) {
                throw new NullPointerException("Null interface");
            }
        }
        Collections.addAll(hashSet7, qVarArr3);
        aVarArr[2] = new a(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new d(i11), hashSet9);
        a.C0409a b9 = a.b(new q(me.d.class, Executor.class));
        b9.f29625f = new a2.b(i10);
        aVarArr[3] = b9.b();
        return Arrays.asList(aVarArr);
    }
}
