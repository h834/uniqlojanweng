package j8;

import aj.t;
import android.content.res.AssetManager;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: MappingLocalImpl.kt */
/* loaded from: classes.dex */
public final class g implements f {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f17853a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final AssetManager f17854b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final File f17855c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final jh.h f17856d;

    /* compiled from: MappingLocalImpl.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class a extends oh.a<List<? extends l>> {
    }

    public g(@NotNull String productCategoryMappingLocalFilename, @NotNull AssetManager assetManager, @NotNull File productCategoryMappingCacheFile, @NotNull jh.h gson) {
        Intrinsics.checkNotNullParameter(productCategoryMappingLocalFilename, "productCategoryMappingLocalFilename");
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(productCategoryMappingCacheFile, "productCategoryMappingCacheFile");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.f17853a = productCategoryMappingLocalFilename;
        this.f17854b = assetManager;
        this.f17855c = productCategoryMappingCacheFile;
        this.f17856d = gson;
    }

    @Override // j8.f
    public final boolean a(@NotNull j8.a mapping) {
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        try {
            FileWriter fileWriter = new FileWriter(this.f17855c, false);
            try {
                fileWriter.write(this.f17856d.j(mapping));
                Unit unit = Unit.f21786a;
                t.F(fileWriter, null);
                return true;
            } finally {
            }
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // j8.f
    public final j8.a b() {
        boolean z10;
        try {
            FileReader fileReader = new FileReader(this.f17855c);
            try {
                j8.a aVar = (j8.a) this.f17856d.b(fileReader, j8.a.class);
                t.F(fileReader, null);
                if (!Intrinsics.a(aVar.b(), "ok")) {
                    return null;
                }
                return aVar;
            } finally {
            }
        } catch (Exception e10) {
            boolean z11 = true;
            if (e10 instanceof JsonIOException) {
                z10 = true;
            } else {
                z10 = e10 instanceof JsonSyntaxException;
            }
            if (!z10) {
                z11 = e10 instanceof FileNotFoundException;
            }
            if (z11) {
                return null;
            }
            throw e10;
        }
    }

    @Override // j8.f
    @NotNull
    public final j8.a c() {
        try {
            InputStream open = this.f17854b.open(this.f17853a);
            Intrinsics.checkNotNullExpressionValue(open, "open(...)");
            InputStreamReader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
            try {
                jh.h hVar = this.f17856d;
                Type type = new a().getType();
                hVar.getClass();
                List list = (List) hVar.c(inputStreamReader, oh.a.get(type));
                Intrinsics.c(list);
                j8.a aVar = new j8.a(new k(list));
                t.F(inputStreamReader, null);
                return aVar;
            } finally {
            }
        } catch (JsonIOException unused) {
            return new j8.a(new k(b0.f39229a));
        } catch (JsonSyntaxException unused2) {
            return new j8.a(new k(b0.f39229a));
        }
    }
}
