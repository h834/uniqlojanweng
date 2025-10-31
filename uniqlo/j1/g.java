package j1;

import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataMigrationInitializer.kt */
/* loaded from: classes.dex */
public final class g<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f17567a = new a();

    /* compiled from: DataMigrationInitializer.kt */
    /* loaded from: classes.dex */
    public static final class a {
        /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Throwable, T] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008c -> B:13:0x006b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008f -> B:13:0x006b). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static final Object a(a aVar, List list, j jVar, cs.a aVar2) {
            e eVar;
            int i10;
            List list2;
            Iterator<T> it;
            ms.y yVar;
            Throwable th2;
            aVar.getClass();
            if (aVar2 instanceof e) {
                eVar = (e) aVar2;
                int i11 = eVar.f17557e;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    eVar.f17557e = i11 - Integer.MIN_VALUE;
                    Object obj = eVar.f17555c;
                    Object obj2 = ds.a.COROUTINE_SUSPENDED;
                    i10 = eVar.f17557e;
                    if (i10 == 0) {
                        if (i10 != 1) {
                            if (i10 == 2) {
                                it = eVar.f17554b;
                                yVar = (ms.y) eVar.f17553a;
                                try {
                                    yr.i.b(obj);
                                } catch (Throwable 
                                /*  JADX ERROR: Method code generation error
                                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                                    	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:367)
                                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:330)
                                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    */
                                /*
                                    r5.getClass()
                                    boolean r0 = r8 instanceof j1.e
                                    if (r0 == 0) goto L16
                                    r0 = r8
                                    j1.e r0 = (j1.e) r0
                                    int r1 = r0.f17557e
                                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r3 = r1 & r2
                                    if (r3 == 0) goto L16
                                    int r1 = r1 - r2
                                    r0.f17557e = r1
                                    goto L1b
                                L16:
                                    j1.e r0 = new j1.e
                                    r0.<init>(r5, r8)
                                L1b:
                                    java.lang.Object r5 = r0.f17555c
                                    ds.a r8 = ds.a.COROUTINE_SUSPENDED
                                    int r1 = r0.f17557e
                                    r2 = 2
                                    r3 = 1
                                    if (r1 == 0) goto L45
                                    if (r1 == r3) goto L3d
                                    if (r1 != r2) goto L35
                                    java.util.Iterator r6 = r0.f17554b
                                    java.util.Iterator r6 = (java.util.Iterator) r6
                                    java.io.Serializable r7 = r0.f17553a
                                    ms.y r7 = (ms.y) r7
                                    yr.i.b(r5)     // Catch: java.lang.Throwable -> L87
                                    goto L6b
                                L35:
                                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                                    r5.<init>(r6)
                                    throw r5
                                L3d:
                                    java.io.Serializable r6 = r0.f17553a
                                    java.util.List r6 = (java.util.List) r6
                                    yr.i.b(r5)
                                    goto L5f
                                L45:
                                    yr.i.b(r5)
                                    java.util.ArrayList r5 = new java.util.ArrayList
                                    r5.<init>()
                                    j1.f r1 = new j1.f
                                    r4 = 0
                                    r1.<init>(r6, r5, r4)
                                    r0.f17553a = r5
                                    r0.f17557e = r3
                                    java.lang.Object r6 = r7.a(r1, r0)
                                    if (r6 != r8) goto L5e
                                    goto L9d
                                L5e:
                                    r6 = r5
                                L5f:
                                    ms.y r5 = new ms.y
                                    r5.<init>()
                                    java.lang.Iterable r6 = (java.lang.Iterable) r6
                                    java.util.Iterator r6 = r6.iterator()
                                    r7 = r5
                                L6b:
                                    boolean r5 = r6.hasNext()
                                    if (r5 == 0) goto L95
                                    java.lang.Object r5 = r6.next()
                                    kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                                    r0.f17553a = r7     // Catch: java.lang.Throwable -> L87
                                    r1 = r6
                                    java.util.Iterator r1 = (java.util.Iterator) r1     // Catch: java.lang.Throwable -> L87
                                    r0.f17554b = r1     // Catch: java.lang.Throwable -> L87
                                    r0.f17557e = r2     // Catch: java.lang.Throwable -> L87
                                    java.lang.Object r5 = r5.invoke(r0)     // Catch: java.lang.Throwable -> L87
                                    if (r5 != r8) goto L6b
                                    goto L9d
                                L87:
                                    r5 = move-exception
                                    T r1 = r7.f23716a
                                    if (r1 != 0) goto L8f
                                    r7.f23716a = r5
                                    goto L6b
                                L8f:
                                    java.lang.Throwable r1 = (java.lang.Throwable) r1
                                    yr.a.a(r1, r5)
                                    goto L6b
                                L95:
                                    T r5 = r7.f23716a
                                    java.lang.Throwable r5 = (java.lang.Throwable) r5
                                    if (r5 != 0) goto L9e
                                    kotlin.Unit r8 = kotlin.Unit.f21786a
                                L9d:
                                    return r8
                                L9e:
                                    throw r5
                                */
                                throw new UnsupportedOperationException("Method not decompiled: j1.g.a.a(j1.g$a, java.util.List, j1.j, cs.a):java.lang.Object");
                            }
                        }
                    }
