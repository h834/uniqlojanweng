package m1;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.protobuf.CodedOutputStream;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.y;
import j1.l;
import j1.p;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import l1.e;
import l1.f;
import l1.g;
import m1.e;
import org.jetbrains.annotations.NotNull;
import zr.l0;
import zr.z;

/* compiled from: PreferencesSerializer.kt */
/* loaded from: classes.dex */
public final class g implements l<e> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f23046a = new g();

    /* compiled from: PreferencesSerializer.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23047a;

        static {
            int[] iArr = new int[g.b.values().length];
            iArr[g.b.BOOLEAN.ordinal()] = 1;
            iArr[g.b.FLOAT.ordinal()] = 2;
            iArr[g.b.DOUBLE.ordinal()] = 3;
            iArr[g.b.INTEGER.ordinal()] = 4;
            iArr[g.b.LONG.ordinal()] = 5;
            iArr[g.b.STRING.ordinal()] = 6;
            iArr[g.b.STRING_SET.ordinal()] = 7;
            iArr[g.b.VALUE_NOT_SET.ordinal()] = 8;
            f23047a = iArr;
        }
    }

    @Override // j1.l
    public final m1.a a() {
        return new m1.a(true, 1);
    }

    @Override // j1.l
    public final Unit b(Object obj, p.b bVar) {
        l1.g j10;
        Map<e.a<?>, Object> a10 = ((e) obj).a();
        e.a s10 = l1.e.s();
        for (Map.Entry<e.a<?>, Object> entry : a10.entrySet()) {
            e.a<?> key = entry.getKey();
            Object value = entry.getValue();
            String str = key.f23042a;
            if (value instanceof Boolean) {
                g.a G = l1.g.G();
                boolean booleanValue = ((Boolean) value).booleanValue();
                G.l();
                l1.g.u((l1.g) G.f3237b, booleanValue);
                j10 = G.j();
                Intrinsics.checkNotNullExpressionValue(j10, "newBuilder().setBoolean(value).build()");
            } else if (value instanceof Float) {
                g.a G2 = l1.g.G();
                float floatValue = ((Number) value).floatValue();
                G2.l();
                l1.g.v((l1.g) G2.f3237b, floatValue);
                j10 = G2.j();
                Intrinsics.checkNotNullExpressionValue(j10, "newBuilder().setFloat(value).build()");
            } else if (value instanceof Double) {
                g.a G3 = l1.g.G();
                double doubleValue = ((Number) value).doubleValue();
                G3.l();
                l1.g.s((l1.g) G3.f3237b, doubleValue);
                j10 = G3.j();
                Intrinsics.checkNotNullExpressionValue(j10, "newBuilder().setDouble(value).build()");
            } else if (value instanceof Integer) {
                g.a G4 = l1.g.G();
                int intValue = ((Number) value).intValue();
                G4.l();
                l1.g.w((l1.g) G4.f3237b, intValue);
                j10 = G4.j();
                Intrinsics.checkNotNullExpressionValue(j10, "newBuilder().setInteger(value).build()");
            } else if (value instanceof Long) {
                g.a G5 = l1.g.G();
                long longValue = ((Number) value).longValue();
                G5.l();
                l1.g.p((l1.g) G5.f3237b, longValue);
                j10 = G5.j();
                Intrinsics.checkNotNullExpressionValue(j10, "newBuilder().setLong(value).build()");
            } else if (value instanceof String) {
                g.a G6 = l1.g.G();
                G6.l();
                l1.g.q((l1.g) G6.f3237b, (String) value);
                j10 = G6.j();
                Intrinsics.checkNotNullExpressionValue(j10, "newBuilder().setString(value).build()");
            } else if (value instanceof Set) {
                g.a G7 = l1.g.G();
                f.a t7 = l1.f.t();
                t7.l();
                l1.f.q((l1.f) t7.f3237b, (Set) value);
                G7.l();
                l1.g.r((l1.g) G7.f3237b, t7);
                j10 = G7.j();
                Intrinsics.checkNotNullExpressionValue(j10, "newBuilder().setStringSet(\n                    StringSet.newBuilder().addAllStrings(value as Set<String>)\n                ).build()");
            } else {
                throw new IllegalStateException(Intrinsics.i(value.getClass().getName(), "PreferencesSerializer does not support type: "));
            }
            s10.getClass();
            str.getClass();
            s10.l();
            l1.e.q((l1.e) s10.f3237b).put(str, j10);
        }
        l1.e j11 = s10.j();
        int f10 = j11.f();
        Logger logger = CodedOutputStream.f3067c;
        if (f10 > 4096) {
            f10 = 4096;
        }
        CodedOutputStream.c cVar = new CodedOutputStream.c(bVar, f10);
        j11.i(cVar);
        if (cVar.f3072i > 0) {
            cVar.d1();
        }
        return Unit.f21786a;
    }

    @Override // j1.l
    public final m1.a c(@NotNull FileInputStream input) {
        int i10;
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            l1.e t7 = l1.e.t(input);
            Intrinsics.checkNotNullExpressionValue(t7, "{\n                PreferencesProto.PreferenceMap.parseFrom(input)\n            }");
            e.b[] pairs = new e.b[0];
            Intrinsics.checkNotNullParameter(pairs, "pairs");
            m1.a aVar = new m1.a(false, 1);
            e.b[] pairs2 = (e.b[]) Arrays.copyOf(pairs, 0);
            Intrinsics.checkNotNullParameter(pairs2, "pairs");
            aVar.c();
            if (pairs2.length <= 0) {
                Map<String, l1.g> r10 = t7.r();
                Intrinsics.checkNotNullExpressionValue(r10, "preferencesProto.preferencesMap");
                for (Map.Entry<String, l1.g> entry : r10.entrySet()) {
                    String name = entry.getKey();
                    l1.g value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    g.b F = value.F();
                    if (F == null) {
                        i10 = -1;
                    } else {
                        i10 = a.f23047a[F.ordinal()];
                    }
                    switch (i10) {
                        case -1:
                            throw new CorruptionException("Value case is null.");
                        case 0:
                        default:
                            throw new NoWhenBranchMatchedException();
                        case 1:
                            Intrinsics.checkNotNullParameter(name, "name");
                            e.a<?> key = new e.a<>(name);
                            Boolean valueOf = Boolean.valueOf(value.x());
                            Intrinsics.checkNotNullParameter(key, "key");
                            aVar.d(key, valueOf);
                            break;
                        case 2:
                            Intrinsics.checkNotNullParameter(name, "name");
                            e.a<?> key2 = new e.a<>(name);
                            Float valueOf2 = Float.valueOf(value.A());
                            Intrinsics.checkNotNullParameter(key2, "key");
                            aVar.d(key2, valueOf2);
                            break;
                        case 3:
                            Intrinsics.checkNotNullParameter(name, "name");
                            e.a<?> key3 = new e.a<>(name);
                            Double valueOf3 = Double.valueOf(value.z());
                            Intrinsics.checkNotNullParameter(key3, "key");
                            aVar.d(key3, valueOf3);
                            break;
                        case 4:
                            Intrinsics.checkNotNullParameter(name, "name");
                            e.a<?> key4 = new e.a<>(name);
                            Integer valueOf4 = Integer.valueOf(value.B());
                            Intrinsics.checkNotNullParameter(key4, "key");
                            aVar.d(key4, valueOf4);
                            break;
                        case 5:
                            Intrinsics.checkNotNullParameter(name, "name");
                            e.a<?> key5 = new e.a<>(name);
                            Long valueOf5 = Long.valueOf(value.C());
                            Intrinsics.checkNotNullParameter(key5, "key");
                            aVar.d(key5, valueOf5);
                            break;
                        case 6:
                            Intrinsics.checkNotNullParameter(name, "name");
                            e.a<?> key6 = new e.a<>(name);
                            String D = value.D();
                            Intrinsics.checkNotNullExpressionValue(D, "value.string");
                            Intrinsics.checkNotNullParameter(key6, "key");
                            aVar.d(key6, D);
                            break;
                        case 7:
                            Intrinsics.checkNotNullParameter(name, "name");
                            e.a<?> key7 = new e.a<>(name);
                            y.c s10 = value.E().s();
                            Intrinsics.checkNotNullExpressionValue(s10, "value.stringSet.stringsList");
                            Set R = z.R(s10);
                            Intrinsics.checkNotNullParameter(key7, "key");
                            aVar.d(key7, R);
                            break;
                        case 8:
                            throw new CorruptionException("Value not set.");
                    }
                }
                return new m1.a((Map<e.a<?>, Object>) l0.l(aVar.a()), true);
            }
            pairs2[0].getClass();
            aVar.d(null, null);
            throw null;
        } catch (InvalidProtocolBufferException e10) {
            throw new CorruptionException(e10);
        }
    }
}
