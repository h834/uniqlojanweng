package zs;

import kotlin.Unit;
import ms.y;
import org.jetbrains.annotations.NotNull;

/* compiled from: Errors.kt */
/* loaded from: classes2.dex */
public final class l<T> implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f<T> f39308a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y<Throwable> f39309b;

    /* compiled from: Errors.kt */
    @es.e(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", l = {158}, m = "emit")
    /* loaded from: classes2.dex */
    public static final class a extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public l f39310a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f39311b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l<T> f39312c;

        /* renamed from: d, reason: collision with root package name */
        public int f39313d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(l<? super T> lVar, cs.a<? super a> aVar) {
            super(aVar);
            this.f39312c = lVar;
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39311b = obj;
            this.f39313d |= Integer.MIN_VALUE;
            return this.f39312c.d(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(f<? super T> fVar, y<Throwable> yVar) {
        this.f39308a = fVar;
        this.f39309b = yVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // zs.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(T t7, @NotNull cs.a<? super Unit> aVar) {
        a aVar2;
        int i10;
        Object obj;
        l<T> lVar;
        if (aVar instanceof a) {
            aVar2 = (a) aVar;
            int i11 = aVar2.f39313d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar2.f39313d = i11 - Integer.MIN_VALUE;
                Object obj2 = aVar2.f39311b;
                ds.a aVar3 = ds.a.COROUTINE_SUSPENDED;
                i10 = aVar2.f39313d;
                if (i10 == 0) {
                    if (i10 == 1) {
                        lVar = aVar2.f39310a;
                        try {
                            yr.i.b(obj2);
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
                            this = this;
                            boolean r0 = r6 instanceof zs.l.a
                            if (r0 == 0) goto L13
                            r0 = r6
                            zs.l$a r0 = (zs.l.a) r0
                            int r1 = r0.f39313d
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.f39313d = r1
                            goto L18
                        L13:
                            zs.l$a r0 = new zs.l$a
                            r0.<init>(r4, r6)
                        L18:
                            java.lang.Object r6 = r0.f39311b
                            ds.a r1 = ds.a.COROUTINE_SUSPENDED
                            int r2 = r0.f39313d
                            r3 = 1
                            if (r2 == 0) goto L33
                            if (r2 != r3) goto L2b
                            zs.l r5 = r0.f39310a
                            yr.i.b(r6)     // Catch: java.lang.Throwable -> L29
                            goto L43
                        L29:
                            r6 = move-exception
                            goto L49
                        L2b:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L33:
                            yr.i.b(r6)
                            zs.f<T> r6 = r4.f39308a     // Catch: java.lang.Throwable -> L46
                            r0.f39310a = r4     // Catch: java.lang.Throwable -> L46
                            r0.f39313d = r3     // Catch: java.lang.Throwable -> L46
                            java.lang.Object r5 = r6.d(r5, r0)     // Catch: java.lang.Throwable -> L46
                            if (r5 != r1) goto L43
                            return r1
                        L43:
                            kotlin.Unit r5 = kotlin.Unit.f21786a
                            return r5
                        L46:
                            r5 = move-exception
                            r6 = r5
                            r5 = r4
                        L49:
                            ms.y<java.lang.Throwable> r5 = r5.f39309b
                            r5.f23716a = r6
                            throw r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: zs.l.d(java.lang.Object, cs.a):java.lang.Object");
                    }
                }
