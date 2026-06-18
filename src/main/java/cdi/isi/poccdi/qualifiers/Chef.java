// ======================================================================
// AUCUNE annotation CDI ici : c'est juste l'interface commune.
//   Les qualifiers (@Italien / @Japonais) sont sur les IMPLEMENTATIONS.
// ======================================================================
package cdi.isi.poccdi.qualifiers;

/**
 * Concept 3 : qualifiers.
 *
 * Un meme metier (Chef) avec PLUSIEURS specialites. CDI ne peut pas deviner
 * quel chef on veut : on leve l'ambiguite avec des qualifiers (@Italien, @Japonais).
 */
public interface Chef {
    String preparerSpecialite();
}
