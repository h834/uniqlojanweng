package h5;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import n4.o;
import org.jetbrains.annotations.NotNull;
import r4.c;

/* compiled from: WorkManagerImplExt.kt */
/* loaded from: classes.dex */
public final class n0 {
    @NotNull
    public static final l0 a(@NotNull Context context, @NotNull androidx.work.a configuration) {
        o.a aVar;
        boolean z10;
        boolean z11;
        String str;
        boolean z12;
        String str2;
        boolean z13;
        boolean z14;
        boolean z15;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        s5.c workTaskExecutor = new s5.c(configuration.f5978b);
        final Context context2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context.applicationContext");
        q5.q executor = workTaskExecutor.f30465a;
        Intrinsics.checkNotNullExpressionValue(executor, "workTaskExecutor.serialTaskExecutor");
        boolean z16 = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(executor, "queryExecutor");
        a7.g clock = configuration.f5979c;
        Intrinsics.checkNotNullParameter(clock, "clock");
        if (z16) {
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(WorkDatabase.class, "klass");
            aVar = new o.a(context2, null);
            aVar.f24052j = true;
        } else {
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(WorkDatabase.class, "klass");
            if (!kotlin.text.n.k("androidx.work.workdb")) {
                o.a aVar2 = new o.a(context2, "androidx.work.workdb");
                aVar2.f24051i = new c.InterfaceC0399c() { // from class: h5.z
                    @Override // r4.c.InterfaceC0399c
                    public final r4.c a(c.b configuration2) {
                        boolean z17;
                        Context context3 = context2;
                        Intrinsics.checkNotNullParameter(context3, "$context");
                        Intrinsics.checkNotNullParameter(configuration2, "configuration");
                        Intrinsics.checkNotNullParameter(context3, "context");
                        Intrinsics.checkNotNullParameter(context3, "context");
                        String str3 = configuration2.f29007b;
                        c.a callback = configuration2.f29008c;
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        if (callback != null) {
                            if (str3 != null && str3.length() != 0) {
                                z17 = false;
                            } else {
                                z17 = true;
                            }
                            if (true ^ z17) {
                                c.b configuration3 = new c.b(context3, str3, callback, true, true);
                                Intrinsics.checkNotNullParameter(configuration3, "configuration");
                                return new s4.d(configuration3.f29006a, configuration3.f29007b, configuration3.f29008c, configuration3.f29009d, configuration3.f29010e);
                            }
                            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.".toString());
                        }
                        throw new IllegalArgumentException("Must set a callback to create the configuration.".toString());
                    }
                };
                aVar = aVar2;
            } else {
                throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder".toString());
            }
        }
        Intrinsics.checkNotNullParameter(executor, "executor");
        aVar.f24050g = executor;
        b callback = new b(clock);
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = aVar.f24047d;
        arrayList.add(callback);
        aVar.a(i.f15482c);
        aVar.a(new s(context2, 2, 3));
        aVar.a(j.f15484c);
        aVar.a(k.f15485c);
        aVar.a(new s(context2, 5, 6));
        aVar.a(l.f15488c);
        aVar.a(m.f15501c);
        aVar.a(n.f15503c);
        aVar.a(new o0(context2));
        aVar.a(new s(context2, 10, 11));
        aVar.a(e.f15477c);
        aVar.a(f.f15479c);
        aVar.a(g.f15480c);
        aVar.a(h.f15481c);
        aVar.f24054l = false;
        aVar.f24055m = true;
        Executor executor2 = aVar.f24050g;
        if (executor2 == null && aVar.h == null) {
            o.b bVar = o.c.f25524c;
            aVar.h = bVar;
            aVar.f24050g = bVar;
        } else if (executor2 != null && aVar.h == null) {
            aVar.h = executor2;
        } else if (executor2 == null) {
            aVar.f24050g = aVar.h;
        }
        HashSet hashSet = aVar.f24059q;
        LinkedHashSet linkedHashSet = aVar.f24058p;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (!(!linkedHashSet.contains(Integer.valueOf(intValue)))) {
                    throw new IllegalArgumentException(ag.x.f("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ", intValue).toString());
                }
            }
        }
        c.InterfaceC0399c interfaceC0399c = aVar.f24051i;
        if (interfaceC0399c == null) {
            interfaceC0399c = new s4.f();
        }
        c.InterfaceC0399c interfaceC0399c2 = interfaceC0399c;
        if (aVar.f24056n > 0) {
            if (aVar.f24046c != null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.".toString());
        }
        Context context3 = aVar.f24044a;
        String str3 = aVar.f24046c;
        o.d dVar = aVar.f24057o;
        boolean z17 = aVar.f24052j;
        o.c resolve$room_runtime_release = aVar.f24053k.resolve$room_runtime_release(context3);
        Executor executor3 = aVar.f24050g;
        if (executor3 != null) {
            Executor executor4 = aVar.h;
            if (executor4 != null) {
                n4.b databaseConfiguration = new n4.b(context3, str3, interfaceC0399c2, dVar, arrayList, z17, resolve$room_runtime_release, executor3, executor4, aVar.f24054l, aVar.f24055m, linkedHashSet, aVar.f24048e, aVar.f24049f);
                Class<T> klass = aVar.f24045b;
                Intrinsics.checkNotNullParameter(klass, "klass");
                Intrinsics.checkNotNullParameter("_Impl", "suffix");
                Package r42 = klass.getPackage();
                Intrinsics.c(r42);
                String fullPackage = r42.getName();
                String canonicalName = klass.getCanonicalName();
                Intrinsics.c(canonicalName);
                Intrinsics.checkNotNullExpressionValue(fullPackage, "fullPackage");
                if (fullPackage.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    canonicalName = canonicalName.substring(fullPackage.length() + 1);
                    Intrinsics.checkNotNullExpressionValue(canonicalName, "this as java.lang.String).substring(startIndex)");
                }
                String str4 = kotlin.text.n.m(canonicalName, '.', '_') + "_Impl";
                try {
                    if (fullPackage.length() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        str = str4;
                    } else {
                        str = fullPackage + '.' + str4;
                    }
                    Class<?> cls = Class.forName(str, true, klass.getClassLoader());
                    Intrinsics.d(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
                    n4.o oVar = (n4.o) cls.newInstance();
                    oVar.getClass();
                    Intrinsics.checkNotNullParameter(databaseConfiguration, "configuration");
                    oVar.f24036c = oVar.e(databaseConfiguration);
                    Set<Class<Object>> h = oVar.h();
                    BitSet bitSet = new BitSet();
                    Iterator<Class<Object>> it2 = h.iterator();
                    while (true) {
                        boolean hasNext = it2.hasNext();
                        LinkedHashMap linkedHashMap = oVar.f24040g;
                        int i10 = -1;
                        List<Object> list = databaseConfiguration.f23993p;
                        if (hasNext) {
                            Class<Object> next = it2.next();
                            int size = list.size() - 1;
                            if (size >= 0) {
                                while (true) {
                                    int i11 = size - 1;
                                    if (next.isAssignableFrom(list.get(size).getClass())) {
                                        bitSet.set(size);
                                        i10 = size;
                                        break;
                                    }
                                    if (i11 < 0) {
                                        break;
                                    }
                                    size = i11;
                                }
                            }
                            if (i10 >= 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z15) {
                                linkedHashMap.put(next, list.get(i10));
                            } else {
                                throw new IllegalArgumentException(("A required auto migration spec (" + next.getCanonicalName() + ") is missing in the database configuration.").toString());
                            }
                        } else {
                            int size2 = list.size() - 1;
                            if (size2 >= 0) {
                                while (true) {
                                    int i12 = size2 - 1;
                                    if (bitSet.get(size2)) {
                                        if (i12 < 0) {
                                            break;
                                        }
                                        size2 = i12;
                                    } else {
                                        throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.".toString());
                                    }
                                }
                            }
                            for (o4.a aVar3 : oVar.f(linkedHashMap)) {
                                int i13 = aVar3.f25582a;
                                o.d dVar2 = databaseConfiguration.f23982d;
                                LinkedHashMap linkedHashMap2 = dVar2.f24060a;
                                if (linkedHashMap2.containsKey(Integer.valueOf(i13))) {
                                    Map map = (Map) linkedHashMap2.get(Integer.valueOf(i13));
                                    if (map == null) {
                                        map = zr.l0.d();
                                    }
                                    z14 = map.containsKey(Integer.valueOf(aVar3.f25583b));
                                } else {
                                    z14 = false;
                                }
                                if (!z14) {
                                    dVar2.a(aVar3);
                                }
                            }
                            n4.r rVar = (n4.r) n4.o.o(n4.r.class, oVar.g());
                            if (rVar != null) {
                                Intrinsics.checkNotNullParameter(databaseConfiguration, "databaseConfiguration");
                                rVar.f24077a = databaseConfiguration;
                            }
                            n4.a aVar4 = (n4.a) n4.o.o(n4.a.class, oVar.g());
                            n4.i iVar = oVar.f24037d;
                            if (aVar4 == null) {
                                if (databaseConfiguration.f23985g == o.c.WRITE_AHEAD_LOGGING) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                oVar.g().setWriteAheadLoggingEnabled(z12);
                                oVar.f24039f = databaseConfiguration.f23983e;
                                oVar.f24035b = databaseConfiguration.h;
                                Intrinsics.checkNotNullParameter(databaseConfiguration.f23986i, "executor");
                                new ArrayDeque();
                                oVar.f24038e = databaseConfiguration.f23984f;
                                Intent serviceIntent = databaseConfiguration.f23987j;
                                if (serviceIntent == null) {
                                    str2 = "context";
                                } else {
                                    String name = databaseConfiguration.f23980b;
                                    if (name != null) {
                                        Context context4 = databaseConfiguration.f23979a;
                                        iVar.getClass();
                                        str2 = "context";
                                        Intrinsics.checkNotNullParameter(context4, str2);
                                        Intrinsics.checkNotNullParameter(name, "name");
                                        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
                                        Executor executor5 = iVar.f23999a.f24035b;
                                        if (executor5 != null) {
                                            new n4.k(context4, name, serviceIntent, iVar, executor5);
                                        } else {
                                            Intrinsics.k("internalQueryExecutor");
                                            throw null;
                                        }
                                    } else {
                                        throw new IllegalArgumentException("Required value was null.".toString());
                                    }
                                }
                                Map<Class<?>, List<Class<?>>> i14 = oVar.i();
                                BitSet bitSet2 = new BitSet();
                                Iterator<Map.Entry<Class<?>, List<Class<?>>>> it3 = i14.entrySet().iterator();
                                while (true) {
                                    boolean hasNext2 = it3.hasNext();
                                    List<Object> list2 = databaseConfiguration.f23992o;
                                    if (hasNext2) {
                                        Map.Entry<Class<?>, List<Class<?>>> next2 = it3.next();
                                        Class<?> key = next2.getKey();
                                        for (Class<?> cls2 : next2.getValue()) {
                                            int size3 = list2.size() - 1;
                                            if (size3 >= 0) {
                                                while (true) {
                                                    int i15 = size3 - 1;
                                                    if (cls2.isAssignableFrom(list2.get(size3).getClass())) {
                                                        bitSet2.set(size3);
                                                        break;
                                                    }
                                                    if (i15 < 0) {
                                                        break;
                                                    }
                                                    size3 = i15;
                                                }
                                            }
                                            size3 = -1;
                                            if (size3 >= 0) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            if (z13) {
                                                oVar.f24043k.put(cls2, list2.get(size3));
                                            } else {
                                                throw new IllegalArgumentException(("A required type converter (" + cls2 + ") for " + key.getCanonicalName() + " is missing in the database configuration.").toString());
                                            }
                                        }
                                    } else {
                                        int size4 = list2.size() - 1;
                                        if (size4 >= 0) {
                                            while (true) {
                                                int i16 = size4 - 1;
                                                if (bitSet2.get(size4)) {
                                                    if (i16 < 0) {
                                                        break;
                                                    }
                                                    size4 = i16;
                                                } else {
                                                    throw new IllegalArgumentException("Unexpected type converter " + list2.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                                }
                                            }
                                        }
                                        WorkDatabase workDatabase = (WorkDatabase) oVar;
                                        Context applicationContext = context.getApplicationContext();
                                        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
                                        n5.l trackers = new n5.l(applicationContext, workTaskExecutor);
                                        r processor = new r(context.getApplicationContext(), configuration, workTaskExecutor, workDatabase);
                                        m0 schedulersCreator = m0.f15502q;
                                        Intrinsics.checkNotNullParameter(context, str2);
                                        Intrinsics.checkNotNullParameter(configuration, "configuration");
                                        Intrinsics.checkNotNullParameter(workTaskExecutor, "workTaskExecutor");
                                        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
                                        Intrinsics.checkNotNullParameter(trackers, "trackers");
                                        Intrinsics.checkNotNullParameter(processor, "processor");
                                        Intrinsics.checkNotNullParameter(schedulersCreator, "schedulersCreator");
                                        return new l0(context.getApplicationContext(), configuration, workTaskExecutor, workDatabase, schedulersCreator.e(context, configuration, workTaskExecutor, workDatabase, trackers, processor), processor, trackers);
                                    }
                                }
                            } else {
                                iVar.getClass();
                                Intrinsics.checkNotNullParameter(null, "autoCloser");
                                throw null;
                            }
                        }
                    }
                } catch (ClassNotFoundException unused) {
                    throw new RuntimeException("Cannot find implementation for " + klass.getCanonicalName() + ". " + str4 + " does not exist");
                } catch (IllegalAccessException unused2) {
                    throw new RuntimeException("Cannot access the constructor " + klass + ".canonicalName");
                } catch (InstantiationException unused3) {
                    throw new RuntimeException("Failed to create an instance of " + klass + ".canonicalName");
                }
            } else {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        } else {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
    }
}
