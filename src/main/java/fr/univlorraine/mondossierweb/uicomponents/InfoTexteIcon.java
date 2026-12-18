/**
 *
 *  ESUP-Portail MONDOSSIERWEB - Copyright (c) 2016 ESUP-Portail consortium
 *
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 *
 */
package fr.univlorraine.mondossierweb.uicomponents;

import com.vaadin.flow.component.Html;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;

/**
 * Icône d'information destinée à remplacer un texte explicatif sur mobile.
 * Le survol n'y étant pas disponible, le clic (ou Entrée / Espace) affiche le
 * texte dans une notification légère.
 */
public final class InfoTexteIcon {

	/** Durée d'affichage de la notification, en millisecondes. */
	private static final int DUREE_NOTIFICATION = 5000;

	private InfoTexteIcon() {
	}

	/**
	 * Crée l'icône d'information affichant le texte fourni dans une notification.
	 *
	 * @param texteHtml texte explicatif, éventuellement au format HTML
	 * @return l'icône, prête à être ajoutée à un layout
	 */
	public static Icon create(final String texteHtml) {
		final String description = enTexteBrut(texteHtml);
		final Icon infoIcon = VaadinIcon.INFO_CIRCLE.create();
		infoIcon.setSize("var(--lumo-icon-size-s)");
		infoIcon.getElement().setAttribute("title", description);
		infoIcon.getElement().setAttribute("aria-label", description);
		infoIcon.getElement().setAttribute("role", "button");
		infoIcon.getElement().setAttribute("tabindex", "0");
		infoIcon.addClassName("info-button");
		infoIcon.addClickListener(e -> afficher(texteHtml));
		infoIcon.getElement().addEventListener("keydown", event -> {
			final String key = event.getEventData().get("event.key").asString();
			if ("Enter".equals(key) || " ".equals(key)) {
				afficher(texteHtml);
			}
		}).addEventData("event.key");
		return infoIcon;
	}

	/**
	 * Affiche le texte dans une notification contrastée en bas de l'écran.
	 *
	 * @param texteHtml texte explicatif, éventuellement au format HTML
	 */
	public static void afficher(final String texteHtml) {
		final Notification notification = new Notification(new Html("<div>" + texteHtml + "</div>"));
		notification.setDuration(DUREE_NOTIFICATION);
		notification.setPosition(Notification.Position.BOTTOM_CENTER);
		notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
		notification.open();
	}

	/**
	 * Convertit un texte contenant des balises HTML en texte brut, pour les
	 * attributs d'accessibilité (title, aria-label).
	 */
	private static String enTexteBrut(final String html) {
		return html.replaceAll("<[^>]+>", " ").replaceAll("\\s+", " ").trim();
	}

}
