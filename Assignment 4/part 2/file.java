const displayedImage = document.querySelector(".displayed-img");
const thumbBar = document.querySelector(".thumb-bar");

const btn = document.querySelector("button");
const overlay = document.querySelector(".overlay");

const images = [
    {filename: "pic1.jpg", alt: "Close-up of a human eye"},
    {filename: "pic2.jpg", alt: "Rock that looks like a wave"},
    {filename: "pic3.jpg", alt: "Purple and white pansies"},
    {filename: "pic4.jpg", alt: "Section of wall from a pharoah's tomb"},
    {filename: "pic5.jpg", alt: "Large moth on a leaf"}
]

const baseURL = "https://mdn.github.io/shared-assets/images/examples/learn/gallery/";

// Loop for images, mouse click and keyboard events
for (const image of images) {
    const newImage = document.createElement("img");
    newImage.src = `${baseURL}${image.filename}`;
    newImage.alt = image.alt;
    newImage.tabIndex = 0;
    thumbBar.appendChild(newImage);
    newImage.addEventListener("click", updateDisplayedImage);
    newImage.addEventListener("keydown", (e) => {
        if (e.code === "Enter") {
            updateDisplayedImage(e);
        }
    });
}

/**
 * Function to update the displayed image when a thumbnail is clicked
 */
function updateDisplayedImage(e) {
    displayedImage.src = e.target.src;
    displayedImage.alt = e.target.alt;
}

/**
 * darkening the overlay when the button is clicked
 */
btn.addEventListener("click", () => {
    const currentClass = btn.getAttribute("class");
    if (currentClass === "dark") {
        btn.setAttribute("class", "light");
        btn.textContent = "Lighten";
        overlay.style.backgroundColor = "rgba(0 0 0 / 0.5)";
    } else {
        btn.setAttribute("class", "dark");
        btn.textContent = "Darken";
        overlay.style.backgroundColor = "rgba(0 0 0 / 0)";
    }
});